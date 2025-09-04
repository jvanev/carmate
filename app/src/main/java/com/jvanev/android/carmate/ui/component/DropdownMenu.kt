package com.jvanev.android.carmate.ui.component

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.jvanev.android.carmate.data.model.NamedItem
import com.jvanev.android.carmate.ui.theme.Dimens

private val DropdownMenuShape = RoundedCornerShape(
    topStart = 0.dp,
    topEnd = 0.dp,
    bottomEnd = Dimens.CornerRounding.main,
    bottomStart = Dimens.CornerRounding.main,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownMenu(
    items: List<NamedItem>,
    selectedItemIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    label: (@Composable () -> Unit)? = null,
) {
    var expanded by remember { mutableStateOf(false) }
    val bottomCornersRounding by animateDpAsState(
        targetValue = if (expanded) 0.dp else Dimens.CornerRounding.main,
        label = "bottomCornersRounding",
    )
    val shape = RoundedCornerShape(
        topStart = Dimens.CornerRounding.main,
        topEnd = Dimens.CornerRounding.main,
        bottomEnd = bottomCornersRounding,
        bottomStart = bottomCornersRounding,
    )

    Box(
        modifier = modifier
            .graphicsLayer(
                shadowElevation = with(LocalDensity.current) { Dimens.ShadowElevation.box.toPx() },
                shape = shape,
            )
            .background(color = MaterialTheme.colorScheme.surface, shape = shape)
            .clip(shape),
        contentAlignment = Alignment.Center,
    ) {
        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
            BasicTextField(
                value = stringResource(items[selectedItemIndex].nameResource),
                onValueChange = {},
                modifier = Modifier
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    .padding(Dimens.Padding.content)
                    .padding(top = Dimens.Padding.content + Dimens.Spacing.content)
                    .fillMaxWidth(),
                readOnly = true,
                singleLine = true,
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                shape = DropdownMenuShape,
                containerColor = MaterialTheme.colorScheme.surface,
            ) {
                for ((index, item) in items.withIndex()) {
                    DropdownMenuItem(
                        text = { Text(text = stringResource(item.nameResource)) },
                        onClick = {
                            expanded = false
                            onItemSelected(index)
                        },
                        enabled = index != selectedItemIndex,
                    )
                }
            }
        }

        val arrowRotationDegrees by animateFloatAsState(
            targetValue = if (expanded) 180f else 0f,
            label = "dropdownArrowRotationDegrees",
        )

        Icon(
            imageVector = Icons.Rounded.ArrowDropDown,
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .rotate(arrowRotationDegrees),
        )

        if (label != null) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = Dimens.Padding.content, top = Dimens.Padding.content),
            ) {
                CompositionLocalProvider(
                    LocalTextStyle provides MaterialTheme.typography.labelLarge,
                ) {
                    label()
                }
            }
        }
    }
}
