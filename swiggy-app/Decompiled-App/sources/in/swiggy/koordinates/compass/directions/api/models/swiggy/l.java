package in.swiggy.koordinates.compass.directions.api.models.swiggy;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f84908e = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.klytics.transformer.b(7))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84909a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f84910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f84911d;

    public /* synthetic */ l(int i2, String str, c cVar, c cVar2, List list) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, j.f84907a.getDescriptor());
            throw null;
        }
        this.f84909a = str;
        this.b = cVar;
        this.f84910c = cVar2;
        this.f84911d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f84909a, lVar.f84909a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f84910c, lVar.f84910c) && Intrinsics.e(this.f84911d, lVar.f84911d);
    }

    public final int hashCode() {
        return this.f84911d.hashCode() + ((this.f84910c.f84902a.hashCode() + ((this.b.f84902a.hashCode() + (this.f84909a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SwiggyDirectionsRequest(clientId=");
        sb.append(this.f84909a);
        sb.append(", origin=");
        sb.append(this.b);
        sb.append(", destination=");
        sb.append(this.f84910c);
        sb.append(", wayPoints=");
        return androidx.activity.a.p(sb, this.f84911d, ')');
    }

    public l(c cVar, c cVar2, ArrayList arrayList) {
        this.f84909a = "gme-bundltechnologies";
        this.b = cVar;
        this.f84910c = cVar2;
        this.f84911d = arrayList;
    }
}
