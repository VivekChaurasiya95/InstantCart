package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53919a;
    public final /* synthetic */ z b;

    public /* synthetic */ y(z zVar, int i2) {
        this.f53919a = i2;
        this.b = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f53919a;
        z zVar = this.b;
        switch (i2) {
            case 0:
                if (zVar.f53928g) {
                    zVar.f53928g = false;
                    zVar.f53923a.startPostponedEnterTransition();
                    break;
                }
                break;
            default:
                AppCompatActivity appCompatActivity = zVar.f53923a;
                if (!zVar.f53931j && !zVar.f53930i) {
                    int i3 = 1;
                    if (kotlin.text.x.q(appCompatActivity.getIntent().getStringExtra("is_botd_flow"), "true", true) && in.swiggy.android.swiggylynx.utils.e.b()) {
                        zVar.f53930i = true;
                        ViewGroup viewGroup = (ViewGroup) appCompatActivity.findViewById(R.id.content);
                        if (viewGroup != null) {
                            View childAt = viewGroup.getChildAt(0);
                            if (childAt != null) {
                                childAt.setVisibility(8);
                            }
                            zVar.f53926e = childAt;
                            FrameLayout frameLayout = new FrameLayout(appCompatActivity);
                            frameLayout.setBackgroundColor(-1);
                            frameLayout.setVisibility(8);
                            frameLayout.setTransitionName("onBoard_shared_image");
                            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                            boolean zQ = kotlin.text.x.q(appCompatActivity.getIntent().getStringExtra("is_fall_back_image"), "true", true);
                            ImageView imageView = new ImageView(appCompatActivity);
                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, zQ ? 17 : 49));
                            frameLayout.addView(imageView);
                            viewGroup.addView(frameLayout);
                            frameLayout.setFitsSystemWindows(false);
                            w wVar = new w(viewGroup);
                            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                            androidx.core.view.o0.m(frameLayout, wVar);
                            androidx.core.view.m0.c(frameLayout);
                            zVar.f53924c = frameLayout;
                            zVar.f53925d = imageView;
                            in.swiggy.android.feature.collection.usecase.b bVar = new in.swiggy.android.feature.collection.usecase.b(zVar, imageView, zQ, i3);
                            zVar.f53927f = bVar;
                            imageView.getViewTreeObserver().addOnPreDrawListener(bVar);
                            break;
                        } else if (zVar.f53928g) {
                            zVar.f53928g = false;
                            appCompatActivity.startPostponedEnterTransition();
                            break;
                        }
                    }
                }
                if (!zVar.f53931j && !zVar.f53930i && zVar.f53928g) {
                    appCompatActivity.startPostponedEnterTransition();
                    break;
                }
                break;
        }
    }
}
