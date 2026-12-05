package in.swiggy.android.dls.compose.filterchip.model;

import defpackage.w;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.widget.multisizemxn.item.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends n {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f44277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f44278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f44279e;

    public f(String str, h hVar, Function1 function1, int i2) {
        boolean z = (i2 & 4) == 0;
        str.getClass();
        hVar.getClass();
        this.b = str;
        this.f44277c = hVar;
        this.f44278d = z;
        this.f44279e = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f44277c, fVar.f44277c) && this.f44278d == fVar.f44278d && Intrinsics.e(this.f44279e, fVar.f44279e);
    }

    public final int hashCode() {
        int iC = w.c((this.f44277c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, this.f44278d);
        Function1 function1 = this.f44279e;
        return (iC + (function1 == null ? 0 : function1.hashCode())) * 961;
    }

    public final String toString() {
        return "Remote(assetID=" + this.b + ", urlBuilder=" + this.f44277c + ", useCustomSize=" + this.f44278d + ", onImageLoadException=" + this.f44279e + ", placeholderRes=null, errorRes=null)";
    }
}
