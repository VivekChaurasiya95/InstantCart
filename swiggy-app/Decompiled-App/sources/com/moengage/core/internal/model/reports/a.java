package com.moengage.core.internal.model.reports;

import androidx.camera.camera2.internal.l;
import com.moengage.core.internal.model.data.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f24452a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f24453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f24454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f24455e;

    public a(j jVar, ArrayList arrayList, List list, ArrayList arrayList2, List list2) {
        list.getClass();
        list2.getClass();
        this.f24452a = jVar;
        this.b = arrayList;
        this.f24453c = list;
        this.f24454d = arrayList2;
        this.f24455e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f24452a, aVar.f24452a) && this.b.equals(aVar.b) && Intrinsics.e(this.f24453c, aVar.f24453c) && this.f24454d.equals(aVar.f24454d) && Intrinsics.e(this.f24455e, aVar.f24455e);
    }

    public final int hashCode() {
        j jVar = this.f24452a;
        return this.f24455e.hashCode() + androidx.activity.a.c(this.f24454d, l.d(androidx.activity.a.c(this.b, (jVar == null ? 0 : jVar.hashCode()) * 31, 31), 31, this.f24453c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatchCreationMeta(batch=");
        sb.append(this.f24452a);
        sb.append(", droppedEvents=");
        sb.append(this.b);
        sb.append(", batchedEvents=");
        sb.append(this.f24453c);
        sb.append(", droppedDeviceAttributes=");
        sb.append(this.f24454d);
        sb.append(", batchedDeviceAttributes=");
        return androidx.activity.a.p(sb, this.f24455e, ')');
    }
}
