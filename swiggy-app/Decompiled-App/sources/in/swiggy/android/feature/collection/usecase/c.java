package in.swiggy.android.feature.collection.usecase;

import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.j;
import in.swiggy.android.feature.collection.CollectionActivity;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollectionActivity f48246a;
    public final Lazy b;

    public c(CollectionActivity collectionActivity) {
        LinkedHashMap linkedHashMap = in.swiggy.android.swiggylynx.utils.e.f66058a;
        this.f48246a = collectionActivity;
        this.b = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.a(5));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    public final void a() {
        boolean z;
        AppCompatImageView appCompatImageView;
        boolean zF = f();
        CollectionActivity collectionActivity = this.f48246a;
        if (!zF || !in.swiggy.android.swiggylynx.utils.e.b()) {
            collectionActivity.startPostponedEnterTransition();
            return;
        }
        String stringExtra = collectionActivity.getIntent().getStringExtra("is_fall_back_image");
        if (stringExtra != null) {
            z = j.O(stringExtra, false);
        }
        boolean zEquals = Boolean.valueOf(z).equals(Boolean.TRUE);
        in.swiggy.android.commonapp.databinding.b bVar = collectionActivity.C;
        if (bVar == null || (appCompatImageView = bVar.x) == null) {
            collectionActivity.startPostponedEnterTransition();
            return;
        }
        ViewTreeObserver viewTreeObserver = appCompatImageView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnPreDrawListener(new b(this, appCompatImageView, zEquals, 0));
        }
    }

    public final FrameLayout b() {
        in.swiggy.android.commonapp.databinding.b bVar = this.f48246a.C;
        if (bVar != null) {
            return bVar.w;
        }
        return null;
    }

    public final void c() {
        Window window;
        if (f() && in.swiggy.android.swiggylynx.utils.e.b()) {
            CollectionActivity collectionActivity = this.f48246a;
            collectionActivity.getWindow().setBackgroundDrawable(null);
            String stringExtra = collectionActivity.getIntent().getStringExtra("is_fall_back_image");
            if ((stringExtra == null || !j.O(stringExtra, false)) && (window = collectionActivity.getWindow()) != null) {
                com.facebook.appevents.c.b0(window, false);
                window.setStatusBarColor(0);
            }
        }
    }

    public final void d() {
        FrameLayout frameLayoutB = b();
        if (frameLayoutB != null) {
            frameLayoutB.setVisibility(8);
        }
    }

    public final void e() {
        if (f()) {
            FrameLayout frameLayoutB = b();
            if (frameLayoutB == null || frameLayoutB.getVisibility() != 8) {
                n.w(LifecycleOwnerKt.getLifecycleScope(this.f48246a), null, null, new CollectionBrandOfTheDayUseCase$hideBotdOnboardingContainer$1(this, null), 3);
            }
        }
    }

    public final boolean f() {
        String stringExtra = this.f48246a.getIntent().getStringExtra("is_botd_flow");
        return stringExtra != null && j.O(stringExtra, false);
    }

    public final boolean g() {
        FrameLayout frameLayoutB = b();
        if (frameLayoutB != null && frameLayoutB.getVisibility() == 8) {
            return false;
        }
        FrameLayout frameLayoutB2 = b();
        return (frameLayoutB2 != null ? frameLayoutB2.getAlpha() : 0.0f) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void h() {
        if (f() && in.swiggy.android.swiggylynx.utils.e.b()) {
            this.f48246a.postponeEnterTransition();
        }
    }

    public final boolean i() {
        return in.swiggy.android.swiggylynx.utils.e.b() && f();
    }

    public final void j() {
        FrameLayout frameLayout;
        FrameLayout frameLayoutB = b();
        if (frameLayoutB != null) {
            frameLayoutB.setVisibility(0);
        }
        FrameLayout frameLayoutB2 = b();
        if (frameLayoutB2 != null) {
            frameLayoutB2.setAlpha(1.0f);
        }
        in.swiggy.android.commonapp.databinding.b bVar = this.f48246a.C;
        if (bVar == null || (frameLayout = bVar.z) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }
}
