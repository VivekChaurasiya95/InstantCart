package in.swiggy.android.dinersone.ui.bookingDeals;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.dobookinglist.b;
import in.swiggy.android.dobookinglist.c;
import in.swiggy.android.utils.f0;
import in.swiggy.android.utils.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/dinersone/ui/bookingDeals/BookingCardListActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "Lin/swiggy/android/utils/g0;", "<init>", "()V", "do-booking-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BookingCardListActivity extends DaggerAppCompatActivity implements g0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.dobookinglist.databinding.a f41572k;

    @Override // in.swiggy.android.utils.g0
    public final void a(int i2, boolean z) {
        f0.b(this, z);
        in.swiggy.android.dobookinglist.databinding.a aVar = this.f41572k;
        if (aVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        FrameLayout frameLayout = aVar.y;
        frameLayout.getClass();
        in.swiggy.android.dobookinglist.databinding.a aVar2 = this.f41572k;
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
        z zVarE = h.e(this, c.activity_booking_card_list);
        zVarE.getClass();
        this.f41572k = (in.swiggy.android.dobookinglist.databinding.a) zVarE;
        int i2 = BookingCardListFragment.A0;
        BookingCardListFragment bookingCardListFragmentO = androidx.camera.core.c.o();
        bookingCardListFragmentO.setArguments(getIntent().getExtras());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        in.swiggy.android.dobookinglist.databinding.a aVar = this.f41572k;
        if (aVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        if (supportFragmentManager.findFragmentById(aVar.w.getId()) == null) {
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.j(b.fragment_holder, bookingCardListFragmentO, null);
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
    }
}
