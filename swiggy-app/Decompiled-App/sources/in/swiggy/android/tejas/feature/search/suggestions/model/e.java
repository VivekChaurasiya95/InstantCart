package in.swiggy.android.tejas.feature.search.suggestions.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.container.model.ContainerBackground;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final ContainerAnimation animation;
    private final ContainerBackground background;
    private final ItemStyle containerStyle;
    private final d inlineSuggestion;

    @NotNull
    private final String inlineWidgetLink;
    private final boolean showInlineWidget;
    private final boolean showSeparator;

    public e(boolean z, String str, boolean z2, d dVar, ContainerBackground containerBackground, ContainerAnimation containerAnimation, ItemStyle itemStyle) {
        str.getClass();
        this.showInlineWidget = z;
        this.inlineWidgetLink = str;
        this.showSeparator = z2;
        this.inlineSuggestion = dVar;
        this.background = containerBackground;
        this.animation = containerAnimation;
        this.containerStyle = itemStyle;
    }

    public final ContainerAnimation a() {
        return this.animation;
    }

    public final ContainerBackground b() {
        return this.background;
    }

    public final d c() {
        return this.inlineSuggestion;
    }

    public final String d() {
        return this.inlineWidgetLink;
    }

    public final boolean e() {
        return this.showInlineWidget;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.showInlineWidget == eVar.showInlineWidget && Intrinsics.e(this.inlineWidgetLink, eVar.inlineWidgetLink) && this.showSeparator == eVar.showSeparator && Intrinsics.e(this.inlineSuggestion, eVar.inlineSuggestion) && Intrinsics.e(this.background, eVar.background) && Intrinsics.e(this.animation, eVar.animation) && Intrinsics.e(this.containerStyle, eVar.containerStyle);
    }

    public final int hashCode() {
        int iC = w.c(w.b(Boolean.hashCode(this.showInlineWidget) * 31, 31, this.inlineWidgetLink), 31, this.showSeparator);
        d dVar = this.inlineSuggestion;
        int iHashCode = (iC + (dVar == null ? 0 : dVar.hashCode())) * 31;
        ContainerBackground containerBackground = this.background;
        int iHashCode2 = (iHashCode + (containerBackground == null ? 0 : containerBackground.hashCode())) * 31;
        ContainerAnimation containerAnimation = this.animation;
        int iHashCode3 = (iHashCode2 + (containerAnimation == null ? 0 : containerAnimation.hashCode())) * 31;
        ItemStyle itemStyle = this.containerStyle;
        return iHashCode3 + (itemStyle != null ? itemStyle.hashCode() : 0);
    }

    public final String toString() {
        boolean z = this.showInlineWidget;
        String str = this.inlineWidgetLink;
        boolean z2 = this.showSeparator;
        d dVar = this.inlineSuggestion;
        ContainerBackground containerBackground = this.background;
        ContainerAnimation containerAnimation = this.animation;
        ItemStyle itemStyle = this.containerStyle;
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("InlineWidgets(showInlineWidget=", ", inlineWidgetLink=", str, z, ", showSeparator=");
        sbH.append(z2);
        sbH.append(", inlineSuggestion=");
        sbH.append(dVar);
        sbH.append(", background=");
        sbH.append(containerBackground);
        sbH.append(", animation=");
        sbH.append(containerAnimation);
        sbH.append(", containerStyle=");
        sbH.append(itemStyle);
        sbH.append(")");
        return sbH.toString();
    }
}
