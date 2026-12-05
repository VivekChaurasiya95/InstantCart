package in.swiggy.koordinates.compass.directions.dataSource.storage;

import androidx.camera.camera2.internal.l;
import defpackage.w;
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
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f84935d = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.klytics.transformer.b(10)), null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f84936a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84937c;

    public /* synthetic */ j(int i2, String str, String str2, List list) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, h.f84934a.getDescriptor());
            throw null;
        }
        this.f84936a = list;
        this.b = str;
        this.f84937c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f84936a, jVar.f84936a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f84937c, jVar.f84937c);
    }

    public final int hashCode() {
        return this.f84937c.hashCode() + w.b(this.f84936a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoredResponse(polyLinesData=");
        sb.append(this.f84936a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", cacheTime=");
        return l.t(sb, this.f84937c, ')');
    }

    public j(String str, String str2, ArrayList arrayList) {
        this.f84936a = arrayList;
        this.b = str;
        this.f84937c = str2;
    }
}
