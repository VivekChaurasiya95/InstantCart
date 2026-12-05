package in.swiggy.android.widget.reminder.nudge.v2.compose.kit;

import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f76739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f76740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f76741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f76742i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextColor f76743j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f76744k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextColor f76745l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f76746m;

    public b(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, d dVar, e eVar, e eVar2, e eVar3, TextColor textColor, TextColor textColor2, TextColor textColor3, boolean z) {
        this.f76736c = str;
        this.f76737d = aVar;
        this.f76738e = aVar2;
        this.f76739f = dVar;
        this.f76740g = eVar;
        this.f76741h = eVar2;
        this.f76742i = eVar3;
        this.f76743j = textColor;
        this.f76744k = textColor2;
        this.f76745l = textColor3;
        this.f76746m = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f76736c, bVar.f76736c) && Intrinsics.e(this.f76737d, bVar.f76737d) && Intrinsics.e(this.f76738e, bVar.f76738e) && Intrinsics.e(this.f76739f, bVar.f76739f) && Intrinsics.e(this.f76740g, bVar.f76740g) && Intrinsics.e(this.f76741h, bVar.f76741h) && Intrinsics.e(this.f76742i, bVar.f76742i) && this.f76743j == bVar.f76743j && this.f76744k == bVar.f76744k && this.f76745l == bVar.f76745l && this.f76746m == bVar.f76746m;
    }

    public final int hashCode() {
        int iHashCode = (this.f76739f.hashCode() + h.c(this.f76738e, h.c(this.f76737d, this.f76736c.hashCode() * 31, 31), 31)) * 31;
        e eVar = this.f76740g;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        e eVar2 = this.f76741h;
        int iHashCode3 = (iHashCode2 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        e eVar3 = this.f76742i;
        int iHashCode4 = (iHashCode3 + (eVar3 == null ? 0 : eVar3.hashCode())) * 31;
        TextColor textColor = this.f76743j;
        int iHashCode5 = (iHashCode4 + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextColor textColor2 = this.f76744k;
        int iHashCode6 = (iHashCode5 + (textColor2 == null ? 0 : textColor2.hashCode())) * 31;
        TextColor textColor3 = this.f76745l;
        return Boolean.hashCode(this.f76746m) + ((iHashCode6 + (textColor3 != null ? textColor3.hashCode() : 0)) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "reminder_nudge_v2";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f76738e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76736c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f76737d;
    }

    public final String toString() {
        StringBuilder sbW = n0.w("ReminderNudgeV2UiItem(id=", this.f76736c, ", widthDimension=", this.f76737d, ", heightDimension=");
        sbW.append(this.f76738e);
        sbW.append(", dataModel=");
        sbW.append(this.f76739f);
        sbW.append(", productImageData=");
        sbW.append(this.f76740g);
        sbW.append(", headerImageData=");
        sbW.append(this.f76741h);
        sbW.append(", ctaMetaImageData=");
        sbW.append(this.f76742i);
        sbW.append(", headerTitleTextColor=");
        sbW.append(this.f76743j);
        sbW.append(", subTitleTextColor=");
        x0.B(sbW, this.f76744k, ", leftCtaTextColor=", this.f76745l, ", isHeightMatchParent=");
        return w.q(sbW, this.f76746m, ")");
    }
}
