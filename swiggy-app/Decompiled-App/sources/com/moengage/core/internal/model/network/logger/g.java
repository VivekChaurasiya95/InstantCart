package com.moengage.core.internal.model.network.logger;

import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final KSerializer[] f24421d = {null, new kotlinx.serialization.internal.e(new r0(z1.f88597a, n.f88699a), 0), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24422a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24423c;

    public /* synthetic */ g(int i2, String str, String str2, List list) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, e.f24420a.getDescriptor());
            throw null;
        }
        this.f24422a = str;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
        if ((i2 & 4) == 0) {
            this.f24423c = null;
        } else {
            this.f24423c = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f24422a, gVar.f24422a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f24423c, gVar.f24423c);
    }

    public final int hashCode() {
        int iHashCode = this.f24422a.hashCode() * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.f24423c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogRequestLakeField(message=");
        sb.append(this.f24422a);
        sb.append(", logData=");
        sb.append(this.b);
        sb.append(", trace=");
        return l.t(sb, this.f24423c, ')');
    }

    public g(String str, ListBuilder listBuilder, String str2) {
        str.getClass();
        this.f24422a = str;
        this.b = listBuilder;
        this.f24423c = str2;
    }
}
