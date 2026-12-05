package in.swiggy.android.composer.feature.settings.ui.state;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38895a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f38896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f38897d;

    public d(String str, String str2, List list, List list2) {
        str.getClass();
        str2.getClass();
        this.f38895a = str;
        this.b = str2;
        this.f38896c = list;
        this.f38897d = list2;
    }

    public static d a(d dVar, List list, List list2, int i2) {
        String str = dVar.f38895a;
        String str2 = dVar.b;
        if ((i2 & 8) != 0) {
            list2 = dVar.f38897d;
        }
        dVar.getClass();
        str.getClass();
        str2.getClass();
        list.getClass();
        return new d(str, str2, list, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f38895a, dVar.f38895a) && Intrinsics.e(this.b, dVar.b) && this.f38896c.equals(dVar.f38896c) && Intrinsics.e(this.f38897d, dVar.f38897d);
    }

    public final int hashCode() {
        int iD = l.d(w.b(this.f38895a.hashCode() * 31, 31, this.b), 31, this.f38896c);
        List list = this.f38897d;
        return iD + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("RecommendationsAndReminderSection(header=", this.f38895a, ", description=", this.b, ", communicationsChannels=");
        sbW.append(this.f38896c);
        sbW.append(", channelIdentifiersWithNoAlert=");
        sbW.append(this.f38897d);
        sbW.append(")");
        return sbW.toString();
    }
}
