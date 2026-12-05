package in.swiggy.android.tejas.feature.restaurant.model;

import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final CtaBehaviourType behaviour;
    private final ContainerStyleV2 containerStyleV2;
    private final CTA cta;
    private final String subText;

    @NotNull
    private final String text;

    @NotNull
    private final ActionType type;

    public a(String str, CTA cta, CtaBehaviourType ctaBehaviourType, String str2, ContainerStyleV2 containerStyleV2, ActionType actionType) {
        str.getClass();
        ctaBehaviourType.getClass();
        actionType.getClass();
        this.text = str;
        this.cta = cta;
        this.behaviour = ctaBehaviourType;
        this.subText = str2;
        this.containerStyleV2 = containerStyleV2;
        this.type = actionType;
    }

    public final CtaBehaviourType a() {
        return this.behaviour;
    }

    public final CTA b() {
        return this.cta;
    }

    public final String c() {
        return this.subText;
    }

    public final String d() {
        return this.text;
    }

    public final ActionType e() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.cta, aVar.cta) && this.behaviour == aVar.behaviour && Intrinsics.e(this.subText, aVar.subText) && Intrinsics.e(this.containerStyleV2, aVar.containerStyleV2) && this.type == aVar.type;
    }

    public final int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        CTA cta = this.cta;
        int iHashCode2 = (this.behaviour.hashCode() + ((iHashCode + (cta == null ? 0 : cta.hashCode())) * 31)) * 31;
        String str = this.subText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyleV2;
        return this.type.hashCode() + ((iHashCode3 + (containerStyleV2 != null ? containerStyleV2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ActionDataWidget(text=" + this.text + ", cta=" + this.cta + ", behaviour=" + this.behaviour + ", subText=" + this.subText + ", containerStyleV2=" + this.containerStyleV2 + ", type=" + this.type + ")";
    }
}
