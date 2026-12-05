package in.swiggy.dls.im.componentkit.models;

import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84225a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f84226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f84227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f84228e;

    public h(TextStyleV2 textStyleV2, l lVar, c cVar, d dVar, String str) {
        str.getClass();
        lVar.getClass();
        textStyleV2.getClass();
        cVar.getClass();
        this.f84225a = str;
        this.b = dVar;
        this.f84226c = lVar;
        this.f84227d = textStyleV2;
        this.f84228e = cVar;
    }

    public static h a(h hVar, d dVar, l lVar, c cVar, int i2) {
        String str = hVar.f84225a;
        if ((i2 & 2) != 0) {
            dVar = hVar.b;
        }
        d dVar2 = dVar;
        if ((i2 & 4) != 0) {
            lVar = hVar.f84226c;
        }
        l lVar2 = lVar;
        TextStyleV2 textStyleV2 = hVar.f84227d;
        if ((i2 & 16) != 0) {
            cVar = hVar.f84228e;
        }
        c cVar2 = cVar;
        hVar.getClass();
        str.getClass();
        lVar2.getClass();
        textStyleV2.getClass();
        cVar2.getClass();
        return new h(textStyleV2, lVar2, cVar2, dVar2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f84225a, hVar.f84225a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f84226c, hVar.f84226c) && this.f84227d == hVar.f84227d && Intrinsics.e(this.f84228e, hVar.f84228e);
    }

    public final int hashCode() {
        int iHashCode = this.f84225a.hashCode() * 31;
        d dVar = this.b;
        return this.f84228e.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f84227d, (this.f84226c.hashCode() + ((iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31)) * 31, 31);
    }

    public final String toString() {
        return "Text(value=" + this.f84225a + ", containerStyle=" + this.b + ", itemPadding=" + this.f84226c + ", textStyle=" + this.f84227d + ", textColor=" + this.f84228e + ")";
    }
}
