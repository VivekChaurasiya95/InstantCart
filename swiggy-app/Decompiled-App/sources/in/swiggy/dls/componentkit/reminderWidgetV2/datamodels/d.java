package in.swiggy.dls.componentkit.reminderWidgetV2.datamodels;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f81734a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MediaCreativeType f81735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CreativePosition f81736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f81737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f81738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f81739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f81740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f81741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ExpiryTimerDataModel f81742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ReminderWidgetV2DataModel$ViewType f81743k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ThemeType f81744l;

    public d(a aVar, String str, MediaCreativeType mediaCreativeType, CreativePosition creativePosition, String str2, int i2, Function0 function0, boolean z, boolean z2, ExpiryTimerDataModel expiryTimerDataModel, ReminderWidgetV2DataModel$ViewType reminderWidgetV2DataModel$ViewType, ThemeType themeType) {
        reminderWidgetV2DataModel$ViewType.getClass();
        themeType.getClass();
        this.f81734a = aVar;
        this.b = str;
        this.f81735c = mediaCreativeType;
        this.f81736d = creativePosition;
        this.f81737e = str2;
        this.f81738f = i2;
        this.f81739g = function0;
        this.f81740h = z;
        this.f81741i = z2;
        this.f81742j = expiryTimerDataModel;
        this.f81743k = reminderWidgetV2DataModel$ViewType;
        this.f81744l = themeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f81734a.equals(dVar.f81734a) && Intrinsics.e(this.b, dVar.b) && this.f81735c == dVar.f81735c && this.f81736d == dVar.f81736d && Intrinsics.e(this.f81737e, dVar.f81737e) && this.f81738f == dVar.f81738f && this.f81739g.equals(dVar.f81739g) && this.f81740h == dVar.f81740h && this.f81741i == dVar.f81741i && Intrinsics.e(this.f81742j, dVar.f81742j) && this.f81743k == dVar.f81743k && this.f81744l == dVar.f81744l;
    }

    public final int hashCode() {
        int iHashCode = this.f81734a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MediaCreativeType mediaCreativeType = this.f81735c;
        int iHashCode3 = (iHashCode2 + (mediaCreativeType == null ? 0 : mediaCreativeType.hashCode())) * 31;
        CreativePosition creativePosition = this.f81736d;
        int iHashCode4 = (iHashCode3 + (creativePosition == null ? 0 : creativePosition.hashCode())) * 31;
        String str2 = this.f81737e;
        int iC = w.c(w.c(androidx.activity.a.e(this.f81739g, l.b(this.f81738f, (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31, this.f81740h), 31, this.f81741i);
        ExpiryTimerDataModel expiryTimerDataModel = this.f81742j;
        return this.f81744l.hashCode() + ((this.f81743k.hashCode() + ((iC + (expiryTimerDataModel != null ? expiryTimerDataModel.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReminderWidgetV2DataModel(header=");
        sb.append(this.f81734a);
        sb.append(", creativeId=");
        sb.append(this.b);
        sb.append(", creativeType=");
        sb.append(this.f81735c);
        sb.append(", position=");
        sb.append(this.f81736d);
        sb.append(", backgroundColor=");
        androidx.compose.ui.unit.a.y(sb, this.f81737e, ", strokeColor=", this.f81738f, ", onSecondaryCtaClick=");
        sb.append(this.f81739g);
        sb.append(", isHeightMatchParent=");
        sb.append(this.f81740h);
        sb.append(", isDarkTheme=");
        sb.append(this.f81741i);
        sb.append(", expiryTimer=");
        sb.append(this.f81742j);
        sb.append(", viewType=");
        sb.append(this.f81743k);
        sb.append(", themeType=");
        sb.append(this.f81744l);
        sb.append(")");
        return sb.toString();
    }
}
