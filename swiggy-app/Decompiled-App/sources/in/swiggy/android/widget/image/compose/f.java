package in.swiggy.android.widget.image.compose;

import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f73550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f73551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f73552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f73553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f73554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageScaleType f73555j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f73556k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f73557l;

    public f(String str, String str2, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, String str3, boolean z, Integer num, ImageScaleType imageScaleType, boolean z2, c cVar) {
        str2.getClass();
        imageScaleType.getClass();
        this.f73548c = str;
        this.f73549d = str2;
        this.f73550e = aVar;
        this.f73551f = aVar2;
        this.f73552g = str3;
        this.f73553h = z;
        this.f73554i = num;
        this.f73555j = imageScaleType;
        this.f73556k = z2;
        this.f73557l = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f73548c, fVar.f73548c) && Intrinsics.e(this.f73549d, fVar.f73549d) && Intrinsics.e(this.f73550e, fVar.f73550e) && Intrinsics.e(this.f73551f, fVar.f73551f) && Intrinsics.e(this.f73552g, fVar.f73552g) && this.f73553h == fVar.f73553h && Intrinsics.e(this.f73554i, fVar.f73554i) && this.f73555j == fVar.f73555j && this.f73556k == fVar.f73556k && Intrinsics.e(this.f73557l, fVar.f73557l);
    }

    public final int hashCode() {
        int iC = w.c(w.b(h.c(this.f73551f, h.c(this.f73550e, w.b(this.f73548c.hashCode() * 31, 31, this.f73549d), 31), 31), 31, this.f73552g), 31, this.f73553h);
        Integer num = this.f73554i;
        int iC2 = w.c((this.f73555j.hashCode() + ((iC + (num == null ? 0 : num.hashCode())) * 31)) * 31, 31, this.f73556k);
        c cVar = this.f73557l;
        return iC2 + (cVar != null ? cVar.hashCode() : 0);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f73551f;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f73548c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f73550e;
    }

    public final String toString() {
        StringBuilder sbW = w.w("MediaImageItem(id=", this.f73548c, ", imageId=", this.f73549d, ", widthDimension=");
        sbW.append(this.f73550e);
        sbW.append(", heightDimension=");
        sbW.append(this.f73551f);
        sbW.append(", contentDescription=");
        androidx.compose.ui.unit.a.A(sbW, this.f73552g, ", canScale=", this.f73553h, ", placeHolder=");
        sbW.append(this.f73554i);
        sbW.append(", scaleType=");
        sbW.append(this.f73555j);
        sbW.append(", shouldCrossFade=");
        sbW.append(this.f73556k);
        sbW.append(", cornerRadius=");
        sbW.append(this.f73557l);
        sbW.append(")");
        return sbW.toString();
    }
}
