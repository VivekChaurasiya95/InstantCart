package in.swiggy.dls.im.componentkit.models;

import defpackage.w;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f84218a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f84220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f84221e;

    public f(TextStyleV2 textStyleV2, l lVar, c cVar, d dVar, String str) {
        str.getClass();
        textStyleV2.getClass();
        this.f84218a = dVar;
        this.b = lVar;
        this.f84219c = str;
        this.f84220d = textStyleV2;
        this.f84221e = cVar;
    }

    public static f a(f fVar, d dVar, l lVar, c cVar, int i2) {
        if ((i2 & 1) != 0) {
            dVar = fVar.f84218a;
        }
        d dVar2 = dVar;
        if ((i2 & 2) != 0) {
            lVar = fVar.b;
        }
        l lVar2 = lVar;
        String str = fVar.f84219c;
        TextStyleV2 textStyleV2 = fVar.f84220d;
        if ((i2 & 16) != 0) {
            cVar = fVar.f84221e;
        }
        c cVar2 = cVar;
        fVar.getClass();
        lVar2.getClass();
        str.getClass();
        textStyleV2.getClass();
        cVar2.getClass();
        return new f(textStyleV2, lVar2, cVar2, dVar2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f84218a, fVar.f84218a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f84219c, fVar.f84219c) && this.f84220d == fVar.f84220d && Intrinsics.e(this.f84221e, fVar.f84221e);
    }

    public final int hashCode() {
        d dVar = this.f84218a;
        return this.f84221e.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f84220d, w.b((this.b.hashCode() + ((dVar == null ? 0 : dVar.hashCode()) * 31)) * 31, 31, this.f84219c), 31);
    }

    public final String toString() {
        return "DynamicText(containerStyle=" + this.f84218a + ", itemPadding=" + this.b + ", postStringText=" + this.f84219c + ", textStyle=" + this.f84220d + ", textColor=" + this.f84221e + ")";
    }

    public /* synthetic */ f(d dVar, l lVar, TextStyleV2 textStyleV2, c cVar) {
        this(textStyleV2, lVar, cVar, dVar, "");
    }
}
