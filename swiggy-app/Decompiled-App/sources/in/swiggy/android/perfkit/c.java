package in.swiggy.android.perfkit;

import android.content.Intent;
import in.swiggy.android.perfkit.startup.internal.data.ActivityState;
import in.swiggy.android.perfkit.startup.internal.data.AppLaunchType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f61836a;
    public final in.swiggy.android.perfkit.startup.internal.data.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ActivityState f61837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f61838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f61839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f61840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Intent f61841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f61842h;

    public c(f fVar, in.swiggy.android.perfkit.startup.internal.data.a aVar, ActivityState activityState, Integer num, String str, String str2, Intent intent, String str3) {
        activityState.getClass();
        this.f61836a = fVar;
        this.b = aVar;
        this.f61837c = activityState;
        this.f61838d = num;
        this.f61839e = str;
        this.f61840f = str2;
        this.f61841g = intent;
        this.f61842h = str3;
    }

    public final ActivityState a() {
        return this.f61837c;
    }

    public final in.swiggy.android.perfkit.startup.internal.data.a b() {
        return this.b;
    }

    public final Integer c() {
        return this.f61838d;
    }

    public final Intent d() {
        return this.f61841g;
    }

    public final String e() {
        return this.f61839e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f61836a.equals(cVar.f61836a) && this.b.equals(cVar.b) && this.f61837c == cVar.f61837c && Intrinsics.e(this.f61838d, cVar.f61838d) && Intrinsics.e(this.f61839e, cVar.f61839e) && Intrinsics.e(this.f61840f, cVar.f61840f) && Intrinsics.e(this.f61841g, cVar.f61841g) && Intrinsics.e(this.f61842h, cVar.f61842h);
    }

    public final String f() {
        return this.f61840f;
    }

    public final String g() {
        return this.f61842h;
    }

    public final AppLaunchType h() {
        ActivityState activityState = ActivityState.CREATED_NO_STATE;
        ActivityState activityState2 = this.f61837c;
        if (activityState2 == activityState || activityState2 == ActivityState.CREATED_WITH_STATE) {
            return AppLaunchType.WARM;
        }
        return (activityState2 == ActivityState.STARTED || activityState2 == ActivityState.RESUMED) ? AppLaunchType.HOT : AppLaunchType.UNKNOWN;
    }

    public final int hashCode() {
        int iHashCode = (this.f61837c.hashCode() + ((this.b.hashCode() + (this.f61836a.hashCode() * 31)) * 31)) * 31;
        Integer num = this.f61838d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f61839e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f61840f;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Intent intent = this.f61841g;
        int iHashCode5 = (iHashCode4 + (intent == null ? 0 : intent.hashCode())) * 31;
        String str3 = this.f61842h;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final f i() {
        return this.f61836a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WarmAndHotStartUpData(warmAndHotStartUpMetrics=");
        sb.append(this.f61836a);
        sb.append(", appStateInfo=");
        sb.append(this.b);
        sb.append(", activityState=");
        sb.append(this.f61837c);
        sb.append(", importance=");
        sb.append(this.f61838d);
        sb.append(", resumeActivityName=");
        androidx.compose.ui.unit.a.z(sb, this.f61839e, ", resumeActivityReferrer=", this.f61840f, ", resumeActivityIntent=");
        sb.append(this.f61841g);
        sb.append(", resumeFragmentName=");
        sb.append(this.f61842h);
        sb.append(")");
        return sb.toString();
    }
}
