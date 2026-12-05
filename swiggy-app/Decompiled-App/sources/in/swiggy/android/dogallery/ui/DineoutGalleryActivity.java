package in.swiggy.android.dogallery.ui;

import android.os.Build;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.q1;
import androidx.transition.o;
import dagger.android.support.DaggerAppCompatActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/dogallery/ui/DineoutGalleryActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "do-gallery"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutGalleryActivity extends DaggerAppCompatActivity {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.dogallery.databinding.a f47078k;

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        FrameLayout frameLayout;
        super.onCreate(bundle);
        in.swiggy.android.widget.grid.rxcards.view.di.b.i0(this, true);
        in.swiggy.android.widget.grid.rxcards.view.di.b.g0(this, false);
        getWindow().setNavigationBarColor(getColor(in.swiggy.android.dogallery.b.black));
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().setNavigationBarDividerColor(-16777216);
        }
        this.f47078k = (in.swiggy.android.dogallery.databinding.a) androidx.databinding.h.e(this, in.swiggy.android.dogallery.f.activity_dineout_gallery);
        Bundle extras = getIntent().getExtras();
        in.swiggy.android.dogallery.databinding.a aVar = this.f47078k;
        Integer numValueOf = (aVar == null || (frameLayout = aVar.w) == null) ? null : Integer.valueOf(frameLayout.getId());
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (getSupportFragmentManager().findFragmentById(iIntValue) == null) {
                int i2 = DineoutGalleryFragment.c1;
                DineoutGalleryFragment dineoutGalleryFragmentT = o.t();
                dineoutGalleryFragmentT.setArguments(extras);
                q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
                o.v();
                q1VarBeginTransaction.g(iIntValue, dineoutGalleryFragmentT, "DineoutGalleryFragment", 1);
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
            }
        }
    }
}
