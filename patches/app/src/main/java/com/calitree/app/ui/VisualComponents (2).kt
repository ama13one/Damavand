package com.calitree.app.ui

import androidx.compose.foundation.Canvas
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.calitree.app.data.Skill
import com.calitree.app.data.TreeId
import kotlin.math.abs

@Composable
fun CircularProgressChart(
    progress: Float,
    centerTop: String,
    centerBottom: String,
    modifier: Modifier = Modifier
) {
    val cs = MaterialTheme.colorScheme
    Box(modifier.size(112.dp), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(112.dp)) {
            val stroke = 10.dp.toPx()
            drawArc(cs.outline.copy(alpha = 0.35f), -90f, 360f, false, style = Stroke(stroke, cap = StrokeCap.Round))
            drawArc(cs.primary, -90f, 360f * progress.coerceIn(0f, 1f), false, style = Stroke(stroke, cap = StrokeCap.Round))
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Text(centerTop, fontWeight = FontWeight.ExtraBold, fontSize = 21.sp, color = cs.onSurface)
            Text(centerBottom, style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant)
        }
    }
}

@Composable
fun MountainBackdrop(modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val mountain = Path().apply {
            moveTo(0f, h * 0.78f)
            lineTo(w * 0.18f, h * 0.56f)
            lineTo(w * 0.27f, h * 0.66f)
            lineTo(w * 0.48f, h * 0.28f)
            lineTo(w * 0.62f, h * 0.54f)
            lineTo(w * 0.77f, h * 0.38f)
            lineTo(w, h * 0.7f)
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        drawPath(mountain, cs.primary.copy(alpha = 0.045f))
        val ridge = Path().apply {
            moveTo(0f, h * 0.83f)
            lineTo(w * 0.18f, h * 0.61f)
            lineTo(w * 0.27f, h * 0.71f)
            lineTo(w * 0.48f, h * 0.33f)
            lineTo(w * 0.62f, h * 0.59f)
            lineTo(w * 0.77f, h * 0.43f)
            lineTo(w, h * 0.75f)
        }
        drawPath(ridge, cs.primary.copy(alpha = 0.22f), style = Stroke(1.4.dp.toPx(), cap = StrokeCap.Round))
        for (i in 0..5) {
            val y = h * (0.72f + i * 0.045f)
            drawArc(cs.primary.copy(alpha = 0.05f), 8f, 164f, false,
                topLeft = Offset(w * 0.08f, y), size = Size(w * 0.84f, h * 0.22f), style = Stroke(1.dp.toPx()))
        }
        // Decorative heraldic crown and summit mark, kept faint so they never compete with nodes.
        val gold = cs.primary.copy(alpha = 0.30f)
        val crownX = w * 0.09f
        val crownY = h * 0.12f
        val crown = Path().apply {
            moveTo(crownX, crownY + 20.dp.toPx())
            lineTo(crownX + 2.dp.toPx(), crownY + 5.dp.toPx())
            lineTo(crownX + 9.dp.toPx(), crownY + 13.dp.toPx())
            lineTo(crownX + 15.dp.toPx(), crownY + 5.dp.toPx())
            lineTo(crownX + 21.dp.toPx(), crownY + 5.dp.toPx())
            lineTo(crownX + 27.dp.toPx(), crownY + 13.dp.toPx())
            lineTo(crownX + 34.dp.toPx(), crownY + 5.dp.toPx())
            lineTo(crownX + 36.dp.toPx(), crownY + 20.dp.toPx())
            close()
        }
        drawPath(crown, gold.copy(alpha = .10f))
        drawPath(crown, gold, style = Stroke(1.7.dp.toPx(), cap = StrokeCap.Round))
        drawLine(gold, Offset(crownX + 2.dp.toPx(), crownY + 23.dp.toPx()), Offset(crownX + 34.dp.toPx(), crownY + 23.dp.toPx()), 2.dp.toPx(), cap = StrokeCap.Round)
        drawLine(gold, Offset(crownX + 8.dp.toPx(), crownY + 17.dp.toPx()), Offset(crownX + 28.dp.toPx(), crownY + 17.dp.toPx()), 1.dp.toPx())
        drawCircle(gold, 3.dp.toPx(), Offset(crownX + 18.dp.toPx(), crownY + 8.dp.toPx()), style = Stroke(1.dp.toPx()))
        drawCircle(gold, 1.5.dp.toPx(), Offset(crownX + 18.dp.toPx(), crownY + 8.dp.toPx()))
        val peakX = w * .89f
        val peakY = h * .12f
        val peak = Path().apply { moveTo(peakX - 18.dp.toPx(), peakY + 24.dp.toPx()); lineTo(peakX, peakY); lineTo(peakX + 18.dp.toPx(), peakY + 24.dp.toPx()) }
        drawPath(peak, gold, style = Stroke(2.dp.toPx(), cap = StrokeCap.Round))
        drawLine(gold, Offset(peakX - 8.dp.toPx(), peakY + 14.dp.toPx()), Offset(peakX + 7.dp.toPx(), peakY + 14.dp.toPx()), 1.dp.toPx())
    }
}

@Composable
fun TreeExerciseGlyph(skill: Skill, modifier: Modifier = Modifier) {
    val tree = skill.tree
    val id = skill.id.lowercase()
    val color = MaterialTheme.colorScheme.primary
    Canvas(modifier.size(38.dp)) {
        val w = size.width
        val h = size.height
        val sw = 2.8.dp.toPx()
        fun line(x1: Float, y1: Float, x2: Float, y2: Float) = drawLine(color, Offset(x1 * w, y1 * h), Offset(x2 * w, y2 * h), sw, cap = StrokeCap.Round)
        fun circle(x: Float, y: Float, r: Float) = drawCircle(color, r * w, Offset(x * w, y * h), style = Stroke(sw))
        fun head(x: Float, y: Float, r: Float = .065f) = drawCircle(color, r * w, Offset(x * w, y * h))
        when (tree) {
            TreeId.PUSH -> {
                when {
                    id.contains("wall") -> {
                        line(.16f,.12f,.16f,.88f); head(.72f,.38f)
                        line(.67f,.45f,.40f,.56f); line(.62f,.46f,.28f,.42f); line(.28f,.42f,.16f,.42f)
                        line(.40f,.56f,.23f,.75f); line(.40f,.56f,.25f,.82f)
                    }
                    id.contains("dip") -> {
                        line(.18f,.28f,.18f,.85f); line(.82f,.28f,.82f,.85f); head(.50f,.20f)
                        line(.50f,.28f,.50f,.53f); line(.50f,.34f,.23f,.35f); line(.50f,.34f,.77f,.35f)
                        line(.50f,.53f,.40f,.82f); line(.50f,.53f,.60f,.82f)
                    }
                    else -> {
                        head(.78f,.36f); line(.71f,.43f,.42f,.54f)
                        if (id.contains("diamond")) {
                            line(.53f,.50f,.52f,.72f); line(.52f,.72f,.47f,.78f); line(.52f,.72f,.57f,.78f)
                        } else {
                            line(.59f,.48f,.64f,.75f); line(.64f,.75f,.70f,.82f)
                        }
                        line(.42f,.54f,.22f,.70f); line(.22f,.70f,.12f,.70f)
                        line(.44f,.56f,.37f,.78f); line(.37f,.78f,.24f,.82f)
                    }
                }
            }
            TreeId.PULL -> {
                line(.12f,.15f,.88f,.15f)
                if (id.contains("row")) {
                    head(.76f,.48f); line(.69f,.53f,.42f,.55f); line(.42f,.55f,.20f,.75f)
                    line(.62f,.51f,.57f,.34f); line(.57f,.34f,.44f,.30f)
                    line(.44f,.55f,.44f,.72f); line(.44f,.72f,.20f,.75f)
                    line(.57f,.34f,.57f,.18f)
                } else {
                    head(.50f,.34f); line(.50f,.41f,.50f,.62f)
                    line(.43f,.45f,.30f,.18f); line(.57f,.45f,.70f,.18f)
                    line(.50f,.62f,.42f,.84f); line(.50f,.62f,.58f,.84f)
                    if (id.contains("muscle") || id.contains("mu")) {
                        line(.50f,.42f,.70f,.48f); line(.70f,.48f,.84f,.42f)
                    }
                }
            }
            TreeId.LEGS -> {
                head(.50f,.16f); line(.50f,.23f,.50f,.49f)
                if (id.contains("pistol") || id.contains("single") || id.contains("one")) {
                    line(.50f,.34f,.29f,.48f); line(.50f,.34f,.72f,.49f)
                    line(.50f,.49f,.31f,.68f); line(.31f,.68f,.20f,.83f)
                    line(.50f,.49f,.79f,.38f); line(.79f,.38f,.90f,.34f)
                } else if (id.contains("lunge")) {
                    line(.50f,.34f,.30f,.52f); line(.50f,.34f,.69f,.52f)
                    line(.50f,.49f,.26f,.68f); line(.26f,.68f,.12f,.68f)
                    line(.50f,.49f,.77f,.72f); line(.77f,.72f,.91f,.72f)
                } else {
                    line(.50f,.34f,.28f,.52f); line(.50f,.34f,.72f,.52f)
                    line(.50f,.49f,.31f,.68f); line(.31f,.68f,.27f,.86f)
                    line(.50f,.49f,.69f,.68f); line(.69f,.68f,.75f,.86f)
                }
            }
            TreeId.CORE -> {
                if (id.contains("lsit") || id.contains("l_sit")) {
                    head(.34f,.34f); line(.41f,.39f,.64f,.39f); line(.64f,.39f,.64f,.77f)
                    line(.64f,.77f,.91f,.77f); line(.55f,.39f,.55f,.76f); line(.24f,.76f,.74f,.76f)
                } else if (id.contains("dragon")) {
                    head(.15f,.60f); line(.22f,.60f,.48f,.53f); line(.48f,.53f,.72f,.42f)
                    line(.72f,.42f,.88f,.22f); line(.48f,.53f,.73f,.70f)
                } else {
                    head(.20f,.50f); line(.27f,.50f,.58f,.50f); line(.58f,.50f,.82f,.50f)
                    line(.37f,.50f,.30f,.76f); line(.58f,.50f,.66f,.76f)
                    line(.82f,.50f,.88f,.76f)
                }
            }
            TreeId.HANDSTAND -> {
                head(.50f,.84f)
                line(.50f,.77f,.50f,.45f); line(.50f,.52f,.28f,.28f); line(.50f,.52f,.72f,.28f)
                if (id.contains("push") || id.contains("hspu")) {
                    line(.50f,.45f,.39f,.25f); line(.39f,.25f,.30f,.30f)
                    line(.50f,.45f,.61f,.25f); line(.61f,.25f,.70f,.30f)
                } else {
                    line(.50f,.45f,.34f,.20f); line(.50f,.45f,.66f,.20f)
                }
            }
            TreeId.LEVERS -> {
                head(.84f,.50f); line(.77f,.50f,.50f,.50f); line(.50f,.50f,.25f,.50f)
                line(.30f,.50f,.20f,.28f); line(.30f,.50f,.20f,.72f)
                line(.50f,.50f,.52f,.30f); line(.50f,.50f,.52f,.70f)
                if (id.contains("back")) { line(.25f,.50f,.12f,.34f); line(.25f,.50f,.12f,.66f) }
            }
            TreeId.PLANCHE -> {
                head(.84f,.49f); line(.77f,.50f,.48f,.50f); line(.48f,.50f,.25f,.50f)
                line(.27f,.50f,.16f,.76f); line(.48f,.50f,.43f,.72f)
                if (id.contains("tuck")) {
                    line(.48f,.50f,.60f,.70f); line(.60f,.70f,.78f,.70f)
                } else if (id.contains("straddle")) {
                    line(.48f,.50f,.74f,.25f); line(.48f,.50f,.74f,.78f)
                } else {
                    line(.48f,.50f,.65f,.50f); line(.65f,.50f,.80f,.63f)
                }
            }
            TreeId.FLAG -> {
                line(.20f,.10f,.20f,.90f); head(.69f,.33f)
                line(.62f,.39f,.42f,.39f); line(.42f,.39f,.20f,.34f)
                line(.42f,.39f,.20f,.46f); line(.69f,.39f,.87f,.39f)
                line(.50f,.39f,.78f,.39f)
            }
            TreeId.RINGS -> {
                line(.26f,.10f,.26f,.34f); line(.74f,.10f,.74f,.34f)
                circle(.26f,.43f,.10f); circle(.74f,.43f,.10f); head(.50f,.40f)
                line(.50f,.47f,.50f,.68f); line(.43f,.50f,.28f,.40f); line(.57f,.50f,.72f,.40f)
                line(.50f,.68f,.39f,.88f); line(.50f,.68f,.61f,.88f)
            }
        }
    }
}

private fun muscleLoads(skill: Skill): Map<String, Float> {
    // These are illustrative activation estimates, not measured force or EMG values.
    val values = when (skill.tree) {
        TreeId.PUSH -> mutableMapOf("سینه" to .88f, "سرشانه" to .76f, "پشت بازو" to .80f, "جلو بازو" to .10f, "پشت" to .22f, "ساعد" to .32f, "شکم" to .36f, "پهلو" to .18f, "باسن" to .12f, "چهارسر" to .10f, "همسترینگ" to .08f, "ساق" to .06f)
        TreeId.PULL -> mutableMapOf("سینه" to .10f, "سرشانه" to .42f, "پشت بازو" to .18f, "جلو بازو" to .82f, "پشت" to .92f, "ساعد" to .78f, "شکم" to .34f, "پهلو" to .24f, "باسن" to .12f, "چهارسر" to .08f, "همسترینگ" to .08f, "ساق" to .06f)
        TreeId.LEGS -> mutableMapOf("سینه" to .04f, "سرشانه" to .05f, "پشت بازو" to .04f, "جلو بازو" to .04f, "پشت" to .18f, "ساعد" to .08f, "شکم" to .38f, "پهلو" to .22f, "باسن" to .86f, "چهارسر" to .92f, "همسترینگ" to .82f, "ساق" to .72f)
        TreeId.CORE -> mutableMapOf("سینه" to .08f, "سرشانه" to .28f, "پشت بازو" to .06f, "جلو بازو" to .04f, "پشت" to .46f, "ساعد" to .12f, "شکم" to .94f, "پهلو" to .84f, "باسن" to .40f, "چهارسر" to .22f, "همسترینگ" to .18f, "ساق" to .08f)
        TreeId.HANDSTAND -> mutableMapOf("سینه" to .34f, "سرشانه" to .92f, "پشت بازو" to .74f, "جلو بازو" to .08f, "پشت" to .52f, "ساعد" to .48f, "شکم" to .78f, "پهلو" to .62f, "باسن" to .26f, "چهارسر" to .18f, "همسترینگ" to .12f, "ساق" to .10f)
        TreeId.LEVERS -> mutableMapOf("سینه" to .24f, "سرشانه" to .66f, "پشت بازو" to .24f, "جلو بازو" to .52f, "پشت" to .88f, "ساعد" to .62f, "شکم" to .88f, "پهلو" to .58f, "باسن" to .52f, "چهارسر" to .22f, "همسترینگ" to .36f, "ساق" to .10f)
        TreeId.PLANCHE -> mutableMapOf("سینه" to .82f, "سرشانه" to .94f, "پشت بازو" to .82f, "جلو بازو" to .10f, "پشت" to .38f, "ساعد" to .46f, "شکم" to .80f, "پهلو" to .48f, "باسن" to .48f, "چهارسر" to .16f, "همسترینگ" to .12f, "ساق" to .08f)
        TreeId.FLAG -> mutableMapOf("سینه" to .16f, "سرشانه" to .72f, "پشت بازو" to .30f, "جلو بازو" to .44f, "پشت" to .84f, "ساعد" to .72f, "شکم" to .88f, "پهلو" to .94f, "باسن" to .36f, "چهارسر" to .18f, "همسترینگ" to .16f, "ساق" to .08f)
        TreeId.RINGS -> mutableMapOf("سینه" to .74f, "سرشانه" to .70f, "پشت بازو" to .76f, "جلو بازو" to .44f, "پشت" to .74f, "ساعد" to .80f, "شکم" to .52f, "پهلو" to .28f, "باسن" to .12f, "چهارسر" to .08f, "همسترینگ" to .08f, "ساق" to .06f)
    }
    val id = skill.id.lowercase()
    fun adjust(vararg changes: Pair<String, Float>) { changes.forEach { (name, value) -> values[name] = value } }
    when {
        id.contains("wall") -> adjust("سینه" to .46f, "سرشانه" to .30f, "پشت بازو" to .34f, "شکم" to .18f)
        id.contains("incline") -> adjust("سینه" to .62f, "سرشانه" to .48f, "پشت بازو" to .52f)
        id.contains("diamond") -> adjust("سینه" to .76f, "پشت بازو" to .94f, "سرشانه" to .70f)
        id.contains("dip") -> adjust("سینه" to .78f, "سرشانه" to .82f, "پشت بازو" to .92f, "ساعد" to .44f)
        id.contains("decline") -> adjust("سینه" to .82f, "سرشانه" to .90f, "پشت بازو" to .78f)
        id.contains("row") -> adjust("پشت" to .88f, "جلو بازو" to .70f, "ساعد" to .62f, "سینه" to .08f)
        id.contains("hang") -> adjust("ساعد" to .94f, "پشت" to .40f, "جلو بازو" to .18f, "شکم" to .24f)
        id.contains("scap") -> adjust("پشت" to .76f, "سرشانه" to .70f, "ساعد" to .48f, "جلو بازو" to .08f)
        id.contains("neg") || id.contains("pullup") || id.contains("chin") -> adjust("پشت" to .94f, "جلو بازو" to .86f, "ساعد" to .78f, "شکم" to .42f)
        id.contains("nordic") -> adjust("همسترینگ" to .98f, "باسن" to .54f, "شکم" to .42f)
        id.contains("calf") -> adjust("ساق" to .98f, "چهارسر" to .12f, "باسن" to .10f)
        id.contains("pistol") -> adjust("چهارسر" to .96f, "باسن" to .88f, "شکم" to .55f, "ساق" to .48f)
        id.contains("dragon") -> adjust("شکم" to .98f, "پهلو" to .82f, "پشت" to .68f, "باسن" to .54f)
        id.contains("lsit") || id.contains("l_sit") -> adjust("شکم" to .92f, "چهارسر" to .58f, "سرشانه" to .52f, "ساعد" to .48f)
        id.contains("push") && skill.tree == TreeId.HANDSTAND -> adjust("سرشانه" to .98f, "پشت بازو" to .90f, "شکم" to .70f)
        id.contains("planche") -> adjust("سرشانه" to .98f, "سینه" to .90f, "پشت بازو" to .88f, "شکم" to .78f)
        id.contains("flag") -> adjust("پهلو" to .98f, "پشت" to .88f, "سرشانه" to .78f, "ساعد" to .76f)
    }
    return values.mapValues { (_, value) -> value.coerceIn(0f, 1f) }
}

private fun muscleDescription(name: String): String = when (name) {
    "سینه" -> "در فشار دادن و نزدیک‌کردن بازوها به جلوی تنه نقش دارد."
    "سرشانه" -> "به بالا بردن و پایدار نگه‌داشتن بازو کمک می‌کند."
    "پشت بازو" -> "در صاف‌کردن آرنج نقش اصلی دارد."
    "جلو بازو" -> "در خم‌کردن آرنج و کشیدن نقش دارد."
    "پشت" -> "عضلات پشت تنه در کشیدن و پایدارسازی کتف مشارکت می‌کنند."
    "ساعد" -> "در گرفتن و کنترل مچ و دست نقش دارد."
    "شکم" -> "به حفظ ثبات تنه و کنترل وضعیت لگن کمک می‌کند."
    "پهلو" -> "در مقاومت در برابر چرخش و خم‌شدن جانبی تنه نقش دارد."
    "باسن" -> "در بازکردن لگن و پایدارسازی آن مشارکت می‌کند."
    "چهارسر" -> "در صاف‌کردن زانو نقش دارد."
    "همسترینگ" -> "در خم‌کردن زانو و کنترل مفصل ران مشارکت می‌کند."
    else -> "در حرکت مچ پا و پایداری پایین‌تنه مشارکت می‌کند."
}

private fun heatColor(value: Float): Color = when {
    value < .20f -> Color(0xFF59616D)
    value < .45f -> Color(0xFFE0BD45)
    value < .70f -> Color(0xFFFF8B32)
    else -> Color(0xFFE44842)
}

@Composable
fun MuscleHeatmap(skill: Skill, modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    val loads = remember(skill.id) { muscleLoads(skill) }
    var selected by remember(skill.id) { mutableStateOf(loads.maxByOrNull { it.value }?.key ?: "شکم") }
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = cs.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, cs.primary.copy(alpha = .38f))
    ) {
        Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("نقشه حرارتی عضلات", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Text("نمای جلو", style = MaterialTheme.typography.labelMedium, color = cs.onSurfaceVariant)
                Text("نمای پشت", style = MaterialTheme.typography.labelMedium, color = cs.onSurfaceVariant)
            }
            Canvas(
                Modifier.fillMaxWidth().height(218.dp).pointerInput(skill.id) {
                    detectTapGestures { point ->
                        val front = point.x < size.width * .5f
                        val cx = if (front) size.width * .30f else size.width * .70f
                        val xRatio = abs(point.x - cx) / (size.height * .25f).coerceAtLeast(1f)
                        val yRatio = (point.y / size.height).coerceIn(0f, 1f)
                        selected = if (front) {
                            when {
                                yRatio < .27f -> "سرشانه"
                                yRatio < .43f && xRatio < .60f -> "سینه"
                                yRatio < .45f -> "جلو بازو"
                                yRatio < .59f -> "شکم"
                                yRatio < .80f -> "چهارسر"
                                else -> "ساق"
                            }
                        } else {
                            when {
                                yRatio < .30f -> "پشت"
                                yRatio < .48f && xRatio > .58f -> "پشت بازو"
                                yRatio < .57f -> "پشت"
                                yRatio < .68f -> "باسن"
                                yRatio < .82f -> "همسترینگ"
                                else -> "ساق"
                            }
                        }
                    }
                }
            ) {
                val w = size.width
                val h = size.height
                val body = Color(0xFF343B46)
                val outline = Color(0xFF9BA4B2).copy(alpha = .7f)
                val unit = h / 200f
                fun muscle(name: String) = heatColor(loads[name] ?: 0f)
                fun drawFigure(cx: Float, back: Boolean) {
                    val x = cx
                    // neutral silhouette under the color zones
                    drawCircle(body, 11f * unit, Offset(x, 15f * unit))
                    drawRoundRect(body, Offset(x - 6f*unit, 27f*unit), Size(12f*unit, 12f*unit), CornerRadius(4f*unit))
                    drawRoundRect(body, Offset(x - 22f*unit, 38f*unit), Size(44f*unit, 76f*unit), CornerRadius(14f*unit))
                    drawRoundRect(body, Offset(x - 34f*unit, 43f*unit), Size(12f*unit, 61f*unit), CornerRadius(6f*unit))
                    drawRoundRect(body, Offset(x + 22f*unit, 43f*unit), Size(12f*unit, 61f*unit), CornerRadius(6f*unit))
                    drawRoundRect(body, Offset(x - 19f*unit, 108f*unit), Size(15f*unit, 76f*unit), CornerRadius(7f*unit))
                    drawRoundRect(body, Offset(x + 4f*unit, 108f*unit), Size(15f*unit, 76f*unit), CornerRadius(7f*unit))
                    if (!back) {
                        drawCircle(muscle("سرشانه"), 12f*unit, Offset(x-25f*unit, 48f*unit))
                        drawCircle(muscle("سرشانه"), 12f*unit, Offset(x+25f*unit, 48f*unit))
                        drawRoundRect(muscle("سینه"), Offset(x-19f*unit, 48f*unit), Size(38f*unit, 34f*unit), CornerRadius(8f*unit))
                        drawRoundRect(muscle("شکم"), Offset(x-14f*unit, 83f*unit), Size(28f*unit, 26f*unit), CornerRadius(6f*unit))
                        drawRoundRect(muscle("جلو بازو"), Offset(x-34f*unit, 59f*unit), Size(12f*unit, 28f*unit), CornerRadius(6f*unit))
                        drawRoundRect(muscle("جلو بازو"), Offset(x+22f*unit, 59f*unit), Size(12f*unit, 28f*unit), CornerRadius(6f*unit))
                        drawRoundRect(muscle("چهارسر"), Offset(x-18f*unit, 113f*unit), Size(13f*unit, 38f*unit), CornerRadius(6f*unit))
                        drawRoundRect(muscle("چهارسر"), Offset(x+5f*unit, 113f*unit), Size(13f*unit, 38f*unit), CornerRadius(6f*unit))
                    } else {
                        drawRoundRect(muscle("پشت"), Offset(x-18f*unit, 43f*unit), Size(36f*unit, 25f*unit), CornerRadius(7f*unit))
                        drawRoundRect(muscle("پشت"), Offset(x-18f*unit, 69f*unit), Size(36f*unit, 38f*unit), CornerRadius(8f*unit))
                        drawRoundRect(muscle("پشت بازو"), Offset(x-34f*unit, 58f*unit), Size(12f*unit, 30f*unit), CornerRadius(6f*unit))
                        drawRoundRect(muscle("پشت بازو"), Offset(x+22f*unit, 58f*unit), Size(12f*unit, 30f*unit), CornerRadius(6f*unit))
                        drawRoundRect(muscle("باسن"), Offset(x-18f*unit, 108f*unit), Size(36f*unit, 20f*unit), CornerRadius(7f*unit))
                        drawRoundRect(muscle("همسترینگ"), Offset(x-18f*unit, 130f*unit), Size(13f*unit, 25f*unit), CornerRadius(6f*unit))
                        drawRoundRect(muscle("همسترینگ"), Offset(x+5f*unit, 130f*unit), Size(13f*unit, 25f*unit), CornerRadius(6f*unit))
                    }
                    drawRoundRect(muscle("ساق"), Offset(x-17f*unit, 155f*unit), Size(12f*unit, 27f*unit), CornerRadius(6f*unit))
                    drawRoundRect(muscle("ساق"), Offset(x+5f*unit, 155f*unit), Size(12f*unit, 27f*unit), CornerRadius(6f*unit))
                    // thin anatomy contour lines
                    drawRoundRect(outline, Offset(x-22f*unit, 38f*unit), Size(44f*unit, 76f*unit), CornerRadius(14f*unit), style = Stroke(1f*unit))
                    drawLine(outline, Offset(x, 108f*unit), Offset(x, 182f*unit), 1f*unit)
                    drawLine(outline, Offset(x-34f*unit, 43f*unit), Offset(x-28f*unit, 104f*unit), 1f*unit)
                    drawLine(outline, Offset(x+34f*unit, 43f*unit), Offset(x+28f*unit, 104f*unit), 1f*unit)
                }
                drawFigure(w * .30f, false)
                drawFigure(w * .70f, true)
            }
            val value = loads[selected] ?: 0f
            Text(selected + " · " + when { value < .20f -> "کم"; value < .45f -> "ملایم"; value < .70f -> "متوسط"; else -> "زیاد" }, fontWeight = FontWeight.Bold, color = heatColor(value))
            val muscleNames = listOf("سینه", "سرشانه", "پشت بازو", "جلو بازو", "پشت", "ساعد", "شکم", "پهلو", "باسن", "چهارسر", "همسترینگ", "ساق")
            muscleNames.chunked(4).forEach { group ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    group.forEach { name ->
                        Box(Modifier.weight(1f).background(if (selected == name) cs.primaryContainer else cs.surfaceVariant, RoundedCornerShape(9.dp)).clickable { selected = name }.padding(vertical = 7.dp), contentAlignment = Alignment.Center) {
                            Text(name, style = MaterialTheme.typography.labelSmall, color = cs.onSurface, textAlign = TextAlign.Center, maxLines = 1)
                        }
                    }
                }
            }
            Text(muscleDescription(selected), style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
            Text("رنگ‌ها تخمین آموزشیِ درگیری عضله در این حرکت‌اند و اندازه‌گیری مستقیم نیرو نیستند.", style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant)
        }
    }
}

@Composable
fun StageMedal(stage: Int, altitude: Int, unlocked: Boolean, modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    val medalTints = listOf(
        Color(0xFFB88C3C), Color(0xFFC79A42), Color(0xFFD4A64A), Color(0xFFB7A16B), Color(0xFFCA8D48),
        Color(0xFFD0B16A), Color(0xFF9DABB7), Color(0xFFB6A16E), Color(0xFFC28B57), Color(0xFFB9C1C9),
        Color(0xFFC9A35D), Color(0xFF9E9B91), Color(0xFFD1B46E), Color(0xFFE0C47A), Color(0xFFFFD66E)
    )
    val gold = if (unlocked) medalTints[stage.coerceIn(0, medalTints.lastIndex)] else cs.outline.copy(alpha = .5f)
    val summitScale by animateFloatAsState(targetValue = if (stage == 14 && unlocked) 1.08f else 1f, label = "summitMedalScale")
    val stageSymbols = listOf("●", "✦", "◆", "❖", "▲", "✧", "◈", "⬟", "✥", "⛰", "✹", "◉", "❂", "⬢", "♛")
    val symbol = if (unlocked) stageSymbols[stage.coerceIn(0, stageSymbols.lastIndex)] else "•"
    Column(modifier.padding(3.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Box(Modifier.size(56.dp).graphicsLayer { scaleX = summitScale; scaleY = summitScale }.shadow(if (unlocked) 7.dp else 0.dp, CircleShape).background(Brush.linearGradient(listOf(gold.copy(alpha = .55f), gold.copy(alpha = .12f), gold.copy(alpha = .42f))), CircleShape).border(2.dp, gold, CircleShape), contentAlignment = Alignment.Center) {
            Box(Modifier.size(44.dp).background(gold.copy(alpha = if (unlocked) .14f else .05f), CircleShape).border(1.dp, gold.copy(alpha = .8f), CircleShape), contentAlignment = Alignment.Center) {
                Text(symbol, color = gold, fontSize = 19.sp, fontWeight = FontWeight.Black)
            }
        }
        Text(fa(altitude) + "م", style = MaterialTheme.typography.labelSmall, color = if (unlocked) cs.onSurface else cs.onSurfaceVariant)
        Text("DAMAVAND · " + fa(stage + 1), style = MaterialTheme.typography.labelSmall, color = gold, fontWeight = FontWeight.Bold, maxLines = 1)
    }
}
