package in.swiggy.android.clusterwidget;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ClusterWidget$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.clusterwidget.databinding.d> {
    public static final ClusterWidget$binding$1 b = new ClusterWidget$binding$1(2, in.swiggy.android.clusterwidget.databinding.d.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/clusterwidget/databinding/ItemClusterWidgetBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(q.item_cluster_widget, viewGroup);
        int i2 = p.background_image;
        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (appCompatImageView != null) {
            i2 = p.cluster_widget_container;
            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
            if (frameLayout != null) {
                i2 = p.lottie_background_view_stub;
                ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                if (viewStub != null) {
                    i2 = p.rive_background_view_stub;
                    ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                    if (viewStub2 != null) {
                        return new in.swiggy.android.clusterwidget.databinding.d(viewGroup, appCompatImageView, frameLayout, viewStub, viewStub2);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
