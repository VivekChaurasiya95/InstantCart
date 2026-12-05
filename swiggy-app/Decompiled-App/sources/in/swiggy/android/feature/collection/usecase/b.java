package in.swiggy.android.feature.collection.usecase;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.instamart.discovery.landing.compose.screen.y;
import in.swiggy.android.instamart.discovery.landing.compose.screen.z;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48243a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f48245d;

    public /* synthetic */ b(Object obj, ImageView imageView, boolean z, int i2) {
        this.f48243a = i2;
        this.f48244c = obj;
        this.f48245d = imageView;
        this.b = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        Integer intOrNull;
        Integer intOrNull2;
        int i2 = this.f48243a;
        boolean z = this.b;
        int iIntValue = -1;
        Object obj = this.f48244c;
        ImageView imageView = this.f48245d;
        char c2 = 1;
        boolean z2 = false;
        switch (i2) {
            case 0:
                AppCompatImageView appCompatImageView = (AppCompatImageView) imageView;
                c cVar = (c) obj;
                FrameLayout frameLayoutB = cVar.b();
                if (frameLayoutB != null) {
                    frameLayoutB.setVisibility(0);
                }
                LinkedHashMap linkedHashMap = in.swiggy.android.swiggylynx.utils.e.f66058a;
                appCompatImageView.setImageDrawable(in.swiggy.android.swiggylynx.utils.e.a());
                int height = appCompatImageView.getHeight();
                String stringExtra = cVar.f48246a.getIntent().getStringExtra(ComposeSessionReplayConstants.CSS.HEIGHT);
                if (stringExtra != null && (intOrNull = StringsKt.toIntOrNull(stringExtra)) != null) {
                    iIntValue = intOrNull.intValue();
                }
                ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = iIntValue;
                    if (z) {
                        layoutParams.width = iIntValue;
                    }
                    appCompatImageView.setLayoutParams(layoutParams);
                    z2 = height == iIntValue;
                    if (z2) {
                        appCompatImageView.getViewTreeObserver().removeOnPreDrawListener(this);
                        appCompatImageView.post(new a(cVar, c2 == true ? 1 : 0));
                    }
                } else {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                return z2;
            default:
                z zVar = (z) obj;
                FrameLayout frameLayout = zVar.f53924c;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                zVar.b.invoke(Boolean.TRUE);
                LinkedHashMap linkedHashMap2 = in.swiggy.android.swiggylynx.utils.e.f66058a;
                imageView.setImageDrawable(in.swiggy.android.swiggylynx.utils.e.a());
                int height2 = imageView.getHeight();
                String stringExtra2 = zVar.f53923a.getIntent().getStringExtra(ComposeSessionReplayConstants.CSS.HEIGHT);
                if (stringExtra2 != null && (intOrNull2 = StringsKt.toIntOrNull(stringExtra2)) != null) {
                    iIntValue = intOrNull2.intValue();
                }
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                layoutParams2.height = iIntValue;
                if (z) {
                    layoutParams2.width = iIntValue;
                }
                imageView.setLayoutParams(layoutParams2);
                boolean z3 = height2 == iIntValue;
                if (z3) {
                    imageView.getViewTreeObserver().removeOnPreDrawListener(this);
                    zVar.f53927f = null;
                    imageView.post(new y(zVar, z2 ? 1 : 0));
                }
                return z3;
        }
    }
}
