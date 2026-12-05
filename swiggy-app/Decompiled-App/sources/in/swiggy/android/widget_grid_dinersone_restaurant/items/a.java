package in.swiggy.android.widget_grid_dinersone_restaurant.items;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DinersoneSectionType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget_grid_dinersone_restaurant.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f79003a;
    public final DinersoneSectionType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f79004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f79005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f79006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f79007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f79008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f79009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f79010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f79011j;

    public a(b bVar, DinersoneSectionType dinersoneSectionType, AnalyticsData analyticsData, int i2, int i3, int i4, int i5, String str, String str2, String str3) {
        dinersoneSectionType.getClass();
        str.getClass();
        str2.getClass();
        this.f79003a = bVar;
        this.b = dinersoneSectionType;
        this.f79004c = analyticsData;
        this.f79005d = i2;
        this.f79006e = i3;
        this.f79007f = i4;
        this.f79008g = i5;
        this.f79009h = str;
        this.f79010i = str2;
        this.f79011j = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f79003a == aVar.f79003a && this.b == aVar.b && this.f79004c.equals(aVar.f79004c) && this.f79005d == aVar.f79005d && this.f79006e == aVar.f79006e && this.f79007f == aVar.f79007f && this.f79008g == aVar.f79008g && Intrinsics.e(this.f79009h, aVar.f79009h) && Intrinsics.e(this.f79010i, aVar.f79010i) && this.f79011j.equals(aVar.f79011j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f79011j.hashCode() + w.b(w.b(l.b(this.f79008g, l.b(this.f79007f, l.b(this.f79006e, l.b(this.f79005d, (this.f79004c.hashCode() + ((this.b.hashCode() + (this.f79003a.hashCode() * 31)) * 31)) * 31, 31), 31), 31), 31), 31, this.f79009h), 31, this.f79010i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DinersOneItemContext(context=");
        sb.append(this.f79003a);
        sb.append(", sectionType=");
        sb.append(this.b);
        sb.append(", analyticsData=");
        sb.append(this.f79004c);
        sb.append(", dimensionWidth=");
        sb.append(this.f79005d);
        sb.append(", dimensionHeight=");
        l.B(this.f79006e, this.f79007f, ", sectionFinalHeight=", ", verticalPosition=", sb);
        androidx.compose.ui.unit.a.x(sb, this.f79008g, ", screenName=", this.f79009h, ", widgetId=");
        return l.w(sb, this.f79010i, ", requestId=", this.f79011j, ")");
    }
}
