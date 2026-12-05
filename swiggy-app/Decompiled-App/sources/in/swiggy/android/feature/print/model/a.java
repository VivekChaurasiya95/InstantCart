package in.swiggy.android.feature.print.model;

import defpackage.w;
import in.swiggy.android.tejas.print.data.o;
import in.swiggy.android.tejas.print.data.t;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49729a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.grid.di.a f49730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f49731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f49732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f49733f;

    public a(String str, String str2, in.swiggy.android.widget.instamart.grid.di.a aVar, boolean z, o oVar, i iVar) {
        str.getClass();
        str2.getClass();
        oVar.getClass();
        this.f49729a = str;
        this.b = str2;
        this.f49730c = aVar;
        this.f49731d = z;
        this.f49732e = oVar;
        this.f49733f = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f49729a, aVar.f49729a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f49730c, aVar.f49730c) && this.f49731d == aVar.f49731d && Intrinsics.e(this.f49732e, aVar.f49732e) && Intrinsics.e(this.f49733f, aVar.f49733f);
    }

    public final int hashCode() {
        return this.f49733f.hashCode() + ((this.f49732e.hashCode() + w.c((this.f49730c.hashCode() + w.b(this.f49729a.hashCode() * 31, 31, this.b)) * 31, 31, this.f49731d)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ConfigurationOptionData(title=", this.f49729a, ", subTitle=", this.b, ", interactionWidgetTypeData=");
        sbW.append(this.f49730c);
        sbW.append(", isDividerVisible=");
        sbW.append(this.f49731d);
        sbW.append(", itemInfo=");
        sbW.append(this.f49732e);
        sbW.append(", controllerOperations=");
        sbW.append(this.f49733f);
        sbW.append(")");
        return sbW.toString();
    }
}
