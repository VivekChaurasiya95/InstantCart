package in.swiggy.android.discovery.reorder;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.core.view.x0;
import androidx.lifecycle.LifecycleOwnerKt;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/discovery/reorder/SearchOnReorderActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/discovery/reorder/u;", "Lin/swiggy/android/databinding/i;", "Lin/swiggy/android/commoninterfaces/f;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SearchOnReorderActivity extends BaseMvvmActivity<u, in.swiggy.android.databinding.i> implements in.swiggy.android.commoninterfaces.f {
    public static final /* synthetic */ int y = 0;
    public in.swiggy.android.cartkit.interfaces.a v;
    public in.swiggy.android.menupage.d w;
    public boolean x;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.reorder.SearchOnReorderActivity$onCreate$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass3(SearchOnReorderActivity searchOnReorderActivity) {
            super(0, searchOnReorderActivity, SearchOnReorderActivity.class, "onDone", "onDone()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SearchOnReorderActivity searchOnReorderActivity = (SearchOnReorderActivity) this.receiver;
            int i2 = SearchOnReorderActivity.y;
            View currentFocus = searchOnReorderActivity.getCurrentFocus();
            if (currentFocus != null) {
                currentFocus.clearFocus();
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.discovery.reorder.SearchOnReorderActivity$onCreate$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass4(SearchOnReorderActivity searchOnReorderActivity) {
            super(0, searchOnReorderActivity, SearchOnReorderActivity.class, "onDone", "onDone()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SearchOnReorderActivity searchOnReorderActivity = (SearchOnReorderActivity) this.receiver;
            int i2 = SearchOnReorderActivity.y;
            View currentFocus = searchOnReorderActivity.getCurrentFocus();
            if (currentFocus != null) {
                currentFocus.clearFocus();
            }
            return Unit.f87273a;
        }
    }

    public SearchOnReorderActivity() {
        super(in.swiggy.android.t.activity_reorder_on_search, kotlin.jvm.internal.q.a(u.class));
    }

    @Override // in.swiggy.android.commoninterfaces.f
    public final String R() {
        return ((u) D0()).j();
    }

    public final void U0() {
        View currentFocus = getCurrentFocus();
        boolean zQ = false;
        if (currentFocus != null) {
            WeakHashMap weakHashMap = x0.f10008a;
            k2 k2VarA = p0.a(currentFocus);
            if (k2VarA != null) {
                zQ = k2VarA.f9964a.q(8);
            }
        }
        if (zQ) {
            return;
        }
        ((in.swiggy.android.databinding.i) C0()).B.w.requestFocus();
        SwiggyEditTextView swiggyEditTextView = ((in.swiggy.android.databinding.i) C0()).B.w;
        swiggyEditTextView.getClass();
        in.swiggy.android.restaurantlistingpage.repeatitems.e.J(swiggyEditTextView, true, 270);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getAction() == 1) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                Rect rect = new Rect();
                EditText editText = (EditText) currentFocus;
                editText.getGlobalVisibleRect(rect);
                if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    editText.clearFocus();
                    Object systemService = getSystemService("input_method");
                    systemService.getClass();
                    ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
                }
            }
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e2) {
            androidx.camera.core.impl.utils.executor.i.B();
            w.f("SearchActivity", "onDispatchTouchEvent", e2);
            return false;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.activity.u.b(this);
        in.swiggy.android.listingkit.interfaces.k kVarI = ((u) D0()).I();
        in.swiggy.android.cartkit.interfaces.a aVar = this.v;
        if (aVar == null) {
            Intrinsics.l("cartCommunicationService");
            throw null;
        }
        new androidx.constraintlayout.core.motion.utils.f(this, kVarI, aVar, ((u) D0()).L2()).o(((u) D0()).R3().b());
        in.swiggy.android.cartkit.interfaces.a aVar2 = this.v;
        if (aVar2 == null) {
            Intrinsics.l("cartCommunicationService");
            throw null;
        }
        in.swiggy.android.menupage.d dVar = this.w;
        if (dVar == null) {
            Intrinsics.l("menuLaunchService");
            throw null;
        }
        Object obj = N0().get();
        obj.getClass();
        new in.swiggy.android.accounts.fragmentservices.impl.e(this, aVar2, dVar, (IFeatureFlags) obj).E(((u) D0()).T3());
        ((in.swiggy.android.databinding.i) C0()).B.w.post(new Runnable() { // from class: in.swiggy.android.discovery.reorder.q
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = SearchOnReorderActivity.y;
                this.f42351a.U0();
            }
        });
        SwiggyEditTextView swiggyEditTextView = ((in.swiggy.android.databinding.i) C0()).B.w;
        swiggyEditTextView.getClass();
        in.swiggy.android.widget.grid.rxcards.view.di.b.e0(swiggyEditTextView, new AnonymousClass3(this), new AnonymousClass4(this));
        final int i2 = 0;
        new in.swiggy.dls.componentkit.basecrouton.ui.j(((u) D0()).S3().x1, LifecycleOwnerKt.getLifecycleScope(this), getLifecycle(), new Function1(this) { // from class: in.swiggy.android.discovery.reorder.r
            public final /* synthetic */ SearchOnReorderActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                ViewStub viewStub;
                ViewStub viewStub2;
                int i3 = i2;
                View viewInflate = null;
                SearchOnReorderActivity searchOnReorderActivity = this.b;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                switch (i3) {
                    case 0:
                        int i4 = SearchOnReorderActivity.y;
                        androidx.compose.runtime.internal.b bVar = ((in.swiggy.android.databinding.i) searchOnReorderActivity.C0()).x.w;
                        bVar.getClass();
                        try {
                            if (bVar.m()) {
                                viewInflate = (View) bVar.f6553c;
                            } else if (zBooleanValue && (viewStub = (ViewStub) bVar.f6552a) != null) {
                                viewInflate = viewStub.inflate();
                            }
                            break;
                        } catch (Exception unused) {
                        }
                        if (viewInflate != null) {
                            in.swiggy.android.feature.logout.a.c(viewInflate);
                        }
                        break;
                    default:
                        int i5 = SearchOnReorderActivity.y;
                        androidx.compose.runtime.internal.b bVar2 = ((in.swiggy.android.databinding.i) searchOnReorderActivity.C0()).x.y;
                        bVar2.getClass();
                        try {
                            if (bVar2.m()) {
                                viewInflate = (View) bVar2.f6553c;
                            } else if (zBooleanValue && (viewStub2 = (ViewStub) bVar2.f6552a) != null) {
                                viewInflate = viewStub2.inflate();
                            }
                            break;
                        } catch (Exception unused2) {
                        }
                        if (viewInflate != null) {
                            in.swiggy.android.feature.logout.a.c(viewInflate);
                        }
                        break;
                }
                return viewInflate;
            }
        });
        final int i3 = 1;
        new in.swiggy.dls.componentkit.basecrouton.ui.j(((u) D0()).S3().A1, LifecycleOwnerKt.getLifecycleScope(this), getLifecycle(), new Function1(this) { // from class: in.swiggy.android.discovery.reorder.r
            public final /* synthetic */ SearchOnReorderActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                ViewStub viewStub;
                ViewStub viewStub2;
                int i4 = i3;
                View viewInflate = null;
                SearchOnReorderActivity searchOnReorderActivity = this.b;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                switch (i4) {
                    case 0:
                        int i5 = SearchOnReorderActivity.y;
                        androidx.compose.runtime.internal.b bVar = ((in.swiggy.android.databinding.i) searchOnReorderActivity.C0()).x.w;
                        bVar.getClass();
                        try {
                            if (bVar.m()) {
                                viewInflate = (View) bVar.f6553c;
                            } else if (zBooleanValue && (viewStub = (ViewStub) bVar.f6552a) != null) {
                                viewInflate = viewStub.inflate();
                            }
                            break;
                        } catch (Exception unused) {
                        }
                        if (viewInflate != null) {
                            in.swiggy.android.feature.logout.a.c(viewInflate);
                        }
                        break;
                    default:
                        int i6 = SearchOnReorderActivity.y;
                        androidx.compose.runtime.internal.b bVar2 = ((in.swiggy.android.databinding.i) searchOnReorderActivity.C0()).x.y;
                        bVar2.getClass();
                        try {
                            if (bVar2.m()) {
                                viewInflate = (View) bVar2.f6553c;
                            } else if (zBooleanValue && (viewStub2 = (ViewStub) bVar2.f6552a) != null) {
                                viewInflate = viewStub2.inflate();
                            }
                            break;
                        } catch (Exception unused2) {
                        }
                        if (viewInflate != null) {
                            in.swiggy.android.feature.logout.a.c(viewInflate);
                        }
                        break;
                }
                return viewInflate;
            }
        });
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        View currentFocus = getCurrentFocus();
        boolean zQ = false;
        if (currentFocus != null) {
            WeakHashMap weakHashMap = x0.f10008a;
            k2 k2VarA = p0.a(currentFocus);
            if (k2VarA != null) {
                zQ = k2VarA.f9964a.q(8);
            }
        }
        this.x = zQ;
        if (zQ) {
            com.facebook.appevents.internal.e.E(this, ((in.swiggy.android.databinding.i) C0()).A);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.x) {
            this.x = false;
            U0();
        }
    }
}
