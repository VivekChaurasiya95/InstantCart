package in.swiggy.android.commonsui.rv;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32359a;
    public final ItemThemeType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f32360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BusinessLine f32361d;

    public j(int i2, ItemThemeType itemThemeType, i iVar, BusinessLine businessLine) {
        itemThemeType.getClass();
        this.f32359a = i2;
        this.b = itemThemeType;
        this.f32360c = iVar;
        this.f32361d = businessLine;
    }

    public final int a() {
        return this.f32359a;
    }

    public final ItemThemeType b() {
        return this.b;
    }

    public final i c() {
        return this.f32360c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f32359a == jVar.f32359a && this.b == jVar.b && Intrinsics.e(this.f32360c, jVar.f32360c) && this.f32361d == jVar.f32361d;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Integer.hashCode(this.f32359a) * 31)) * 31;
        i iVar = this.f32360c;
        int iHashCode2 = (iHashCode + (iVar == null ? 0 : iVar.hashCode())) * 31;
        BusinessLine businessLine = this.f32361d;
        return iHashCode2 + (businessLine != null ? businessLine.hashCode() : 0);
    }

    public final String toString() {
        return "ThemeMapperData(layoutId=" + this.f32359a + ", theme=" + this.b + ", viewType=" + this.f32360c + ", businessLine=" + this.f32361d + ")";
    }
}
