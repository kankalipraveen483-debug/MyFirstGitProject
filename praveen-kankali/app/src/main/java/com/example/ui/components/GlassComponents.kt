package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PortfolioData
import com.example.data.PortfolioSection
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.DeepGlassSurface
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GlassBorderLight
import com.example.ui.theme.MidnightIndigo
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AnimatedNebulaBackground(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "nebula_bg")
    val drift by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 18000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "nebula_drift"
    )
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.78f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "nebula_pulse"
    )

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianVoid)
    ) {
        val w = size.width
        val h = size.height

        // Subtle futuristic coordinate grid
        val step = 64.dp.toPx()
        val gridColor = Color.White.copy(alpha = 0.03f)
        var x = 0f
        while (x < w) {
            drawLine(gridColor, Offset(x, 0f), Offset(x, h), strokeWidth = 1f)
            x += step
        }
        var y = 0f
        while (y < h) {
            drawLine(gridColor, Offset(0f, y), Offset(w, y), strokeWidth = 1f)
            y += step
        }

        // Animated neon purple orb (top-left drift)
        val purpleCenter = Offset(
            x = w * (0.18f + 0.08f * cos(drift)),
            y = h * (0.16f + 0.05f * sin(drift))
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    NeonPurple.copy(alpha = 0.24f * pulse),
                    NeonPurple.copy(alpha = 0.06f),
                    Color.Transparent
                ),
                center = purpleCenter,
                radius = w * 0.68f
            ),
            radius = w * 0.68f,
            center = purpleCenter
        )

        // Animated cyber cyan orb (top-right / mid drift)
        val cyanCenter = Offset(
            x = w * (0.85f + 0.07f * sin(drift)),
            y = h * (0.36f + 0.08f * cos(drift * 0.8f))
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    CyberCyan.copy(alpha = 0.18f * pulse),
                    ElectricBlue.copy(alpha = 0.06f),
                    Color.Transparent
                ),
                center = cyanCenter,
                radius = w * 0.62f
            ),
            radius = w * 0.62f,
            center = cyanCenter
        )

        // Electric blue ambient glow near lower canvas
        val blueCenter = Offset(
            x = w * (0.45f + 0.1f * cos(drift * 0.6f)),
            y = h * (0.82f + 0.06f * sin(drift * 0.9f))
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    ElectricBlue.copy(alpha = 0.20f * pulse),
                    NeonPurple.copy(alpha = 0.05f),
                    Color.Transparent
                ),
                center = blueCenter,
                radius = w * 0.72f
            ),
            radius = w * 0.72f,
            center = blueCenter
        )
    }
}

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 22.dp,
    glowAccent: Color = CyberCyan,
    contentPadding: PaddingValues = PaddingValues(20.dp),
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val borderBrush = Brush.linearGradient(
        colors = listOf(
            glowAccent.copy(alpha = 0.45f),
            GlassBorderLight,
            NeonPurple.copy(alpha = 0.35f)
        )
    )
    val surfaceModifier = modifier
        .clip(shape)
        .background(
            brush = Brush.linearGradient(
                colors = listOf(
                    DeepGlassSurface.copy(alpha = 0.78f),
                    MidnightIndigo.copy(alpha = 0.68f)
                )
            ),
            shape = shape
        )
        .border(width = 1.dp, brush = borderBrush, shape = shape)
        .then(
            if (onClick != null) {
                Modifier
                    .minimumInteractiveComponentSize()
                    .clickable(onClick = onClick)
            } else {
                Modifier
            }
        )
        .padding(contentPadding)

    Column(modifier = surfaceModifier, content = content)
}

@Composable
fun NeonGradientText(
    text: String,
    style: TextStyle,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        style = style.copy(
            brush = Brush.linearGradient(
                colors = listOf(CyberCyan, ElectricBlue, NeonPurple)
            )
        ),
        modifier = modifier
    )
}

@Composable
fun NeonStatusBadge(
    text: String,
    modifier: Modifier = Modifier,
    accentColor: Color = CyberCyan
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = accentColor.copy(alpha = 0.10f),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.42f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(accentColor)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium,
                color = accentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun SectionHeader(
    tag: String,
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = tag,
            style = MaterialTheme.typography.labelMedium,
            color = CyberCyan
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.displayMedium,
            color = TextPrimary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .width(72.dp)
                .height(3.dp)
                .clip(RoundedCornerShape(50))
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(NeonPurple, ElectricBlue, CyberCyan)
                    )
                )
        )
        if (subtitle != null) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }
    }
}

@Composable
fun ScrollRevealBox(
    delayMillis: Int = 0,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        if (delayMillis > 0) kotlinx.coroutines.delay(delayMillis.toLong())
        visible = true
    }
    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        enter = fadeIn(animationSpec = tween(durationMillis = 420)) +
            slideInVertically(
                animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing),
                initialOffsetY = { it / 8 }
            )
    ) {
        content()
    }
}

@Composable
fun NeonPrimaryButton(
    text: String,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .height(50.dp)
            .testTag(testTag),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = TextPrimary
        ),
        contentPadding = PaddingValues(0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(NeonPurple, ElectricBlue, CyberCyan)
                    ),
                    shape = RoundedCornerShape(14.dp)
                )
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (leadingIcon != null) leadingIcon()
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge,
                    color = ObsidianVoid,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
fun NeonSecondaryButton(
    text: String,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .height(50.dp)
            .testTag(testTag),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(
            width = 1.2.dp,
            brush = Brush.horizontalGradient(listOf(CyberCyan, NeonPurple))
        ),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = DeepGlassSurface.copy(alpha = 0.5f),
            contentColor = TextPrimary
        ),
        contentPadding = PaddingValues(horizontal = 18.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (leadingIcon != null) leadingIcon()
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                color = TextPrimary,
                maxLines = 1
            )
        }
    }
}

@Composable
fun PortfolioStickyNavBar(
    activeSection: PortfolioSection,
    onSelectSection: (PortfolioSection) -> Unit,
    onOpenMobileMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = ObsidianVoid.copy(alpha = 0.84f),
        border = BorderStroke(0.8.dp, GlassBorderLight)
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            val isWide = maxWidth >= 680.dp
            Row(
                modifier = Modifier
                    .widthIn(max = 1080.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Brand Logo
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .minimumInteractiveComponentSize()
                        .clickable { onSelectSection(PortfolioSection.HERO) }
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                        .testTag("nav_brand_home"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                Brush.linearGradient(listOf(NeonPurple, ElectricBlue, CyberCyan))
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = PortfolioData.MONOGRAM,
                            style = MaterialTheme.typography.titleMedium,
                            color = ObsidianVoid,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Column {
                        Text(
                            text = PortfolioData.FULL_NAME,
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            maxLines = 1
                        )
                        Text(
                            text = "AIML • REVA",
                            style = MaterialTheme.typography.labelSmall,
                            color = CyberCyan,
                            maxLines = 1
                        )
                    }
                }

                if (isWide) {
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PortfolioSection.entries.forEach { section ->
                            val isSelected = section == activeSection
                            Surface(
                                onClick = { onSelectSection(section) },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("nav_pill_${section.name.lowercase()}"),
                                shape = RoundedCornerShape(50),
                                color = if (isSelected) {
                                    CyberCyan.copy(alpha = 0.16f)
                                } else {
                                    Color.Transparent
                                },
                                border = if (isSelected) {
                                    BorderStroke(1.dp, CyberCyan.copy(alpha = 0.55f))
                                } else {
                                    null
                                }
                            ) {
                                Text(
                                    text = section.label,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (isSelected) CyberCyan else TextSecondary
                                )
                            }
                        }
                    }
                } else {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = DeepGlassSurface,
                            border = BorderStroke(1.dp, CyberCyan.copy(alpha = 0.35f))
                        ) {
                            Text(
                                text = activeSection.label,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                style = MaterialTheme.typography.labelMedium,
                                color = CyberCyan
                            )
                        }
                        IconButton(
                            onClick = onOpenMobileMenu,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(DeepGlassSurface)
                                .border(1.dp, GlassBorderLight, RoundedCornerShape(12.dp))
                                .testTag("mobile_nav_menu_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Menu,
                                contentDescription = stringResource(R.string.cd_open_menu),
                                tint = TextPrimary
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MobileNavigationSheet(
    activeSection: PortfolioSection,
    onSelectSection: (PortfolioSection) -> Unit,
    onDismiss: () -> Unit
) {
    BackHandler(onBack = onDismiss)
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MidnightIndigo,
        contentColor = TextPrimary,
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = CyberCyan
                    )
                    Text(
                        text = "Navigation",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("mobile_nav_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = stringResource(R.string.cd_close_menu),
                        tint = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            PortfolioSection.entries.forEachIndexed { index, section ->
                val isSelected = section == activeSection
                Surface(
                    onClick = {
                        onSelectSection(section)
                        onDismiss()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("mobile_nav_item_${section.name.lowercase()}"),
                    shape = RoundedCornerShape(14.dp),
                    color = if (isSelected) CyberCyan.copy(alpha = 0.14f) else DeepGlassSurface.copy(alpha = 0.7f),
                    border = BorderStroke(
                        1.dp,
                        if (isSelected) CyberCyan.copy(alpha = 0.55f) else GlassBorderLight
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "0${index + 1}",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isSelected) CyberCyan else TextMuted
                            )
                            Text(
                                text = section.label,
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isSelected) CyberCyan else TextPrimary
                            )
                        }
                        if (isSelected) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(CyberCyan)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PortfolioWireframeGraphic(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "wireframe_art")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wireframe_phase"
    )

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(160.dp)
            .background(
                Brush.linearGradient(
                    listOf(Color(0xFF0A0F29), Color(0xFF131136), Color(0xFF071B2E))
                )
            )
    ) {
        val w = size.width
        val h = size.height

        // Subtle matrix grid
        val gridStep = 24.dp.toPx()
        var gx = 0f
        while (gx < w) {
            drawLine(CyberCyan.copy(alpha = 0.06f), Offset(gx, 0f), Offset(gx, h), 1f)
            gx += gridStep
        }
        var gy = 0f
        while (gy < h) {
            drawLine(NeonPurple.copy(alpha = 0.06f), Offset(0f, gy), Offset(w, gy), 1f)
            gy += gridStep
        }

        // Mock browser glass window
        val cardW = w * 0.72f
        val cardH = h * 0.72f
        val left = (w - cardW) / 2f
        val top = (h - cardH) / 2f

        drawRoundRect(
            color = Color(0xFF10183A).copy(alpha = 0.9f),
            topLeft = Offset(left, top),
            size = Size(cardW, cardH),
            cornerRadius = CornerRadius(14.dp.toPx(), 14.dp.toPx())
        )
        drawRoundRect(
            brush = Brush.linearGradient(listOf(CyberCyan, NeonPurple)),
            topLeft = Offset(left, top),
            size = Size(cardW, cardH),
            cornerRadius = CornerRadius(14.dp.toPx(), 14.dp.toPx()),
            style = Stroke(width = 1.5.dp.toPx())
        )

        // Browser dots
        val dotY = top + 14.dp.toPx()
        drawCircle(NeonPurple, 3.5.dp.toPx(), Offset(left + 14.dp.toPx(), dotY))
        drawCircle(ElectricBlue, 3.5.dp.toPx(), Offset(left + 26.dp.toPx(), dotY))
        drawCircle(CyberCyan, 3.5.dp.toPx(), Offset(left + 38.dp.toPx(), dotY))

        // Animated scanline bar inside wireframe
        val scanY = top + 28.dp.toPx() + (cardH - 42.dp.toPx()) * phase
        drawLine(
            brush = Brush.horizontalGradient(listOf(Color.Transparent, CyberCyan, Color.Transparent)),
            start = Offset(left + 10.dp.toPx(), scanY),
            end = Offset(left + cardW - 10.dp.toPx(), scanY),
            strokeWidth = 2.dp.toPx()
        )

        // UI Skeleton blocks
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(NeonPurple.copy(alpha = 0.55f), CyberCyan.copy(alpha = 0.55f))),
            topLeft = Offset(left + 16.dp.toPx(), top + 30.dp.toPx()),
            size = Size(cardW * 0.45f, 12.dp.toPx()),
            cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
        )
        drawRoundRect(
            color = ElectricBlue.copy(alpha = 0.25f),
            topLeft = Offset(left + 16.dp.toPx(), top + 50.dp.toPx()),
            size = Size(cardW * 0.65f, 8.dp.toPx()),
            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
        )
        drawRoundRect(
            color = CyberCyan.copy(alpha = 0.18f),
            topLeft = Offset(left + 16.dp.toPx(), top + 68.dp.toPx()),
            size = Size(cardW * 0.36f, 24.dp.toPx()),
            cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx()),
            style = Stroke(
                width = 1.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), phase * 24f)
            )
        )
        drawRoundRect(
            color = NeonPurple.copy(alpha = 0.22f),
            topLeft = Offset(left + 24.dp.toPx() + cardW * 0.36f, top + 68.dp.toPx()),
            size = Size(cardW * 0.42f, 24.dp.toPx()),
            cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx())
        )
    }
}
