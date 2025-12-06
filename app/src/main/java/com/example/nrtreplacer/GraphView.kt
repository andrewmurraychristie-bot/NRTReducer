package com.example.nrtreplacer

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View

class GraphView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val linePaint = Paint().apply {
        isAntiAlias = true; strokeWidth = 5f; style = Paint.Style.STROKE; color = Color.parseColor("#03DAC6")
    }
    private val fillPaint = Paint().apply {
        isAntiAlias = true; style = Paint.Style.FILL
    }
    private val gridPaint = Paint().apply {
        isAntiAlias = true; strokeWidth = 2f; color = Color.parseColor("#40FFFFFF"); style = Paint.Style.STROKE
    }
    private val thresholdPaint = Paint().apply {
        isAntiAlias = true; strokeWidth = 3f; style = Paint.Style.STROKE
        pathEffect = DashPathEffect(floatArrayOf(15f, 15f), 0f)
    }
    private val textPaint = Paint().apply {
        isAntiAlias = true; textSize = 30f; color = Color.LTGRAY; textAlign = Paint.Align.LEFT
    }

    private var points: List<Pair<Long, Double>> = emptyList()
    
    private val CEILING = 25.0
    private val FLOOR = 10.0
    private val MAX_Y = 35.0

    fun setData(data: List<Pair<Long, Double>>) {
        points = data
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (points.isEmpty()) return

        val w = width.toFloat()
        val h = height.toFloat()
        val padding = 50f
        val chartH = h - (padding * 2)
        
        // 1. Draw Thresholds
        val scaleY = chartH / MAX_Y.toFloat()
        val ceilY = h - padding - (CEILING.toFloat() * scaleY)
        val floorY = h - padding - (FLOOR.toFloat() * scaleY)
        
        thresholdPaint.color = Color.parseColor("#CF6679") // Red
        canvas.drawLine(padding, ceilY, w, ceilY, thresholdPaint)
        canvas.drawText("Tox", 10f, ceilY - 10, textPaint)

        thresholdPaint.color = Color.parseColor("#018786") // Teal
        canvas.drawLine(padding, floorY, w, floorY, thresholdPaint)
        canvas.drawText("Min", 10f, floorY + 30, textPaint)

        // 2. Draw Curve
        val path = Path()
        val startTime = points.first().first
        val totalDuration = points.last().first - startTime
        
        if (totalDuration <= 0) return

        var isFirst = true
        points.forEach { (time, cp) ->
            val x = padding + ((time - startTime).toFloat() / totalDuration) * (w - padding)
            val y = h - padding - (cp.toFloat() * scaleY)
            
            if (isFirst) { path.moveTo(x, y); isFirst = false } 
            else { path.lineTo(x, y) }
        }
        
        canvas.drawPath(path, linePaint)
        
        // 3. Draw Fill
        val fillPath = Path(path)
        fillPath.lineTo(padding + (w-padding), h - padding)
        fillPath.lineTo(padding, h - padding)
        fillPath.close()
        
        fillPaint.shader = LinearGradient(0f, 0f, 0f, h, Color.parseColor("#4003DAC6"), Color.TRANSPARENT, Shader.TileMode.CLAMP)
        canvas.drawPath(fillPath, fillPaint)
        
        // 4. Draw "Now" Line
        val now = System.currentTimeMillis()
        if (now in startTime..points.last().first) {
            val nowX = padding + ((now - startTime).toFloat() / totalDuration) * (w - padding)
            gridPaint.color = Color.WHITE
            canvas.drawLine(nowX, padding, nowX, h - padding, gridPaint)
        }
    }
}
