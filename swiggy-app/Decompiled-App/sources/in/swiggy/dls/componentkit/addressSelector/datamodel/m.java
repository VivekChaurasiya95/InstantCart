package in.swiggy.dls.componentkit.addressSelector.datamodel;

import androidx.appcompat.widget.a1;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79969a;
    public final in.swiggy.android.discovery.viewmodels.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.a f79970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SwiggyOneInfo$AnimationType f79971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f79972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f79973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f79974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f79975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f79976i;

    public m(String str, in.swiggy.android.discovery.viewmodels.f fVar, in.swiggy.android.dls.a aVar, SwiggyOneInfo$AnimationType swiggyOneInfo$AnimationType, Integer num, Integer num2, ArrayList arrayList, Integer num3, Integer num4) {
        str.getClass();
        this.f79969a = str;
        this.b = fVar;
        this.f79970c = aVar;
        this.f79971d = swiggyOneInfo$AnimationType;
        this.f79972e = num;
        this.f79973f = num2;
        this.f79974g = arrayList;
        this.f79975h = num3;
        this.f79976i = num4;
    }

    public final Function0 a() {
        return this.b;
    }

    public final in.swiggy.android.dls.a b() {
        return this.f79970c;
    }

    public final String c() {
        return this.f79969a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (Intrinsics.e(this.f79969a, mVar.f79969a) && this.b == mVar.b && this.f79970c.equals(mVar.f79970c) && this.f79971d == mVar.f79971d && this.f79972e.equals(mVar.f79972e) && Intrinsics.e(this.f79973f, mVar.f79973f) && this.f79974g.equals(mVar.f79974g) && this.f79975h.equals(mVar.f79975h) && this.f79976i.equals(mVar.f79976i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f79970c.hashCode() + ((this.b.hashCode() + (this.f79969a.hashCode() * 31)) * 31)) * 31;
        SwiggyOneInfo$AnimationType swiggyOneInfo$AnimationType = this.f79971d;
        int iD = com.swiggy.gandalf.widgets.v2.h.d(this.f79972e, (iHashCode + (swiggyOneInfo$AnimationType == null ? 0 : swiggyOneInfo$AnimationType.hashCode())) * 31, 31);
        Integer num = this.f79973f;
        return this.f79976i.hashCode() + com.swiggy.gandalf.widgets.v2.h.d(this.f79975h, androidx.activity.a.c(this.f79974g, (iD + (num != null ? num.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieEnabled(lottieUrl=");
        sb.append(this.f79969a);
        sb.append(", clickListener=");
        sb.append(this.b);
        sb.append(", componentAccessibilityInfo=");
        sb.append(this.f79970c);
        sb.append(", animationType=");
        sb.append(this.f79971d);
        sb.append(", frequency=");
        a1.A(sb, this.f79972e, ", duration=", this.f79973f, ", dynamicInfoV2=");
        sb.append(this.f79974g);
        sb.append(", repeatMode=");
        sb.append(this.f79975h);
        sb.append(", repeatCount=");
        return a1.l(sb, this.f79976i, ")");
    }
}
