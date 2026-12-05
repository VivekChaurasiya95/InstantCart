package in.swiggy.android.doeventdetail.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.utils.f0;
import in.swiggy.android.utils.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/doeventdetail/ui/EventsDetailActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "Lin/swiggy/android/utils/g0;", "<init>", "()V", "do-event-detail"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventsDetailActivity extends DaggerAppCompatActivity implements g0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f47043m = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f47044k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.doeventdetail.databinding.a f47045l;

    public final void C0(Intent intent) {
        String str;
        Bundle extras = intent.getExtras();
        try {
            String str2 = Uri.parse(String.valueOf(extras != null ? extras.getString("deeplink") : null)).getPathSegments().get(1);
            str2.getClass();
            str = str2;
        } catch (Exception e2) {
            w.l("EventsDetailActivity", e2);
            str = "";
        }
        in.swiggy.android.doeventdetail.databinding.a aVar = this.f47045l;
        if (aVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        int id = aVar.w.getId();
        if (str.equals(this.f47044k)) {
            Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(id);
            EventsDetailFragment eventsDetailFragment = fragmentFindFragmentById instanceof EventsDetailFragment ? (EventsDetailFragment) fragmentFindFragmentById : null;
            String strValueOf = String.valueOf(extras != null ? extras.getString("deeplink") : null);
            if (eventsDetailFragment != null) {
                eventsDetailFragment.F1(strValueOf);
                return;
            }
            return;
        }
        q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i2 = EventsDetailFragment.A1;
        EventsDetailFragment eventsDetailFragmentX = androidx.camera.core.impl.utils.executor.i.x();
        eventsDetailFragmentX.setArguments(extras);
        q1VarBeginTransaction.j(id, eventsDetailFragmentX, "EventsDetailFragment");
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
        this.f47044k = str;
    }

    @Override // in.swiggy.android.utils.g0
    public final void a(int i2, boolean z) {
        f0.b(this, z);
        in.swiggy.android.doeventdetail.databinding.a aVar = this.f47045l;
        if (aVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        FrameLayout frameLayout = aVar.y;
        frameLayout.getClass();
        in.swiggy.android.doeventdetail.databinding.a aVar2 = this.f47045l;
        if (aVar2 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        View view = aVar2.x;
        view.getClass();
        f0.a(frameLayout, view, i2);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z zVarE = androidx.databinding.h.e(this, in.swiggy.android.doeventdetail.f.activity_events_detail);
        zVarE.getClass();
        this.f47045l = (in.swiggy.android.doeventdetail.databinding.a) zVarE;
        in.swiggy.android.widget.grid.rxcards.view.di.b.i0(this, true);
        if (bundle != null) {
            String string = bundle.getString("key_current_rest_id", "");
            string.getClass();
            this.f47044k = string;
        }
        Intent intent = getIntent();
        intent.getClass();
        C0(intent);
        getSupportFragmentManager().addOnBackStackChangedListener(new b(this, 0));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        C0(intent);
    }
}
