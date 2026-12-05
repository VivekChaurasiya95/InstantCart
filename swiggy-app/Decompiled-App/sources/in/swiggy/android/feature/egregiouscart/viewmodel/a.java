package in.swiggy.android.feature.egregiouscart.viewmodel;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.facebook.appevents.j;
import defpackage.w;
import in.swiggy.android.analytics.gtm.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f48651a;
    public in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData f48652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f48653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f48654e;

    public a() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f48652c = mutableLiveData;
        this.f48653d = mutableLiveData;
    }

    public final void J3(String str, String str2, String str3) {
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        c cVarQ = aVar.q("menu", str, w.D("{\n\"banner_text\":\"", str2, "\"\n}"), null, androidx.compose.ui.unit.a.j(this.f48654e ? 1 : 0, "{\n\"restaurant_id\":\"", str3, "\",\n\"egregious_cart_type\":1,\n\"ignore_card_check\":", "\n}"));
        in.swiggy.android.analytics.interfaces.a aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.d(cVarQ);
        } else {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
    }

    public final void K3(Integer num) {
        if (this.f48654e && num != null && j.D(0, num)) {
            SharedPreferences sharedPreferences = this.f48651a;
            if (sharedPreferences == null) {
                Intrinsics.l("mSharedPreference");
                throw null;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putLong("egregiousHalfCartSnoozeTimeStamp", System.currentTimeMillis());
            editorEdit.putInt("egregiousHalfCartSnoozeDays", num.intValue());
            editorEdit.apply();
        }
    }
}
