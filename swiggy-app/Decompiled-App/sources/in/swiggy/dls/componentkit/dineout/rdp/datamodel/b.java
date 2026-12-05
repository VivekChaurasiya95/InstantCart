package in.swiggy.dls.componentkit.dineout.rdp.datamodel;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dodineoutwidgets.viewmodels.rdp.d;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f80873a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DoTextInfoV2 f80874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DoTextInfoV2 f80875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f80876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f80877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f80878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f80879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f80880i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AdditionalInfo f80881j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.navigator.b f80882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ThemeType f80883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f80884m;
    public final c n;
    public final d o;
    public final boolean p;

    public b(e eVar, e eVar2, DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, String str, ArrayList arrayList, HashMap map, boolean z, int i2, AdditionalInfo additionalInfo, in.swiggy.android.dodigitalmenu.navigator.b bVar, ThemeType themeType, a aVar, c cVar, d dVar, boolean z2) {
        themeType.getClass();
        this.f80873a = eVar;
        this.b = eVar2;
        this.f80874c = doTextInfoV2;
        this.f80875d = doTextInfoV3;
        this.f80876e = str;
        this.f80877f = arrayList;
        this.f80878g = map;
        this.f80879h = z;
        this.f80880i = i2;
        this.f80881j = additionalInfo;
        this.f80882k = bVar;
        this.f80883l = themeType;
        this.f80884m = aVar;
        this.n = cVar;
        this.o = dVar;
        this.p = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Intrinsics.e(this.f80873a, bVar.f80873a) && Intrinsics.e(this.b, bVar.b) && this.f80874c.equals(bVar.f80874c) && this.f80875d.equals(bVar.f80875d) && Intrinsics.e(this.f80876e, bVar.f80876e) && Intrinsics.e(this.f80877f, bVar.f80877f) && Intrinsics.e(this.f80878g, bVar.f80878g) && this.f80879h == bVar.f80879h && this.f80880i == bVar.f80880i && Intrinsics.e(this.f80881j, bVar.f80881j) && this.f80882k == bVar.f80882k && this.f80883l == bVar.f80883l && Intrinsics.e(this.f80884m, bVar.f80884m) && Intrinsics.e(this.n, bVar.n) && this.o == bVar.o && this.p == bVar.p) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        e eVar = this.f80873a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        e eVar2 = this.b;
        int iA = n0.a(this.f80875d, n0.a(this.f80874c, (iHashCode + (eVar2 == null ? 0 : eVar2.hashCode())) * 31, 31), 31);
        String str = this.f80876e;
        int iHashCode2 = (iA + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.f80877f;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        HashMap map = this.f80878g;
        int iB = l.b(this.f80880i, w.c((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31, 31, this.f80879h), 31);
        AdditionalInfo additionalInfo = this.f80881j;
        int iHashCode4 = (this.f80883l.hashCode() + ((this.f80882k.hashCode() + ((iB + (additionalInfo == null ? 0 : additionalInfo.hashCode())) * 31)) * 31)) * 31;
        a aVar = this.f80884m;
        int iHashCode5 = (iHashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        c cVar = this.n;
        return Boolean.hashCode(this.p) + ((this.o.hashCode() + ((iHashCode5 + (cVar != null ? cVar.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextInfoWidgetDataModel(imageUrl=");
        sb.append(this.f80873a);
        sb.append(", iconUrl=");
        sb.append(this.b);
        sb.append(", description=");
        sb.append(this.f80874c);
        sb.append(", title=");
        sb.append(this.f80875d);
        sb.append(", navigationUrl=");
        androidx.activity.a.A(sb, this.f80876e, ", textContainers=", this.f80877f, ", metaInfoMap=");
        sb.append(this.f80878g);
        sb.append(", hideSeparator=");
        sb.append(this.f80879h);
        sb.append(", backgroundColor=");
        sb.append(this.f80880i);
        sb.append(", locationInfo=");
        sb.append(this.f80881j);
        sb.append(", showAdditionalInfoHalfCard=");
        sb.append(this.f80882k);
        sb.append(", themeType=");
        sb.append(this.f80883l);
        sb.append(", descriptionWithLimiter=");
        sb.append(this.f80884m);
        sb.append(", paddingInfo=");
        sb.append(this.n);
        sb.append(", clickListener=");
        sb.append(this.o);
        sb.append(", isDarkMap=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
