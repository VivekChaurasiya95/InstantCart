package in.swiggy.android.widget.primaryfilters.vegmode;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.appevents.c;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widgets.primaryfilters.d;
import in.swiggy.android.widgets.primaryfilters.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class DiscoveryVegToggle$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.widgets.primaryfilters.databinding.a> {
    public static final DiscoveryVegToggle$binding$1 b = new DiscoveryVegToggle$binding$1(2, in.swiggy.android.widgets.primaryfilters.databinding.a.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/widgets/primaryfilters/databinding/DiscoveryVegToggleLayoutBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        View viewU3;
        View viewU4;
        View viewU5;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(e.discovery_veg_toggle_layout, viewGroup);
        int i2 = d.divider;
        View viewU6 = c.u(viewGroup, i2);
        if (viewU6 != null) {
            i2 = d.toggle_indicator;
            FrameLayout frameLayout = (FrameLayout) c.u(viewGroup, i2);
            if (frameLayout != null && (viewU = c.u(viewGroup, (i2 = d.toggle_indicator_off))) != null && (viewU2 = c.u(viewGroup, (i2 = d.toggle_indicator_pure_veg))) != null && (viewU3 = c.u(viewGroup, (i2 = d.toggle_indicator_veg))) != null) {
                i2 = d.toggle_layout;
                FrameLayout frameLayout2 = (FrameLayout) c.u(viewGroup, i2);
                if (frameLayout2 != null && (viewU4 = c.u(viewGroup, (i2 = d.toggle_off_bg))) != null && (viewU5 = c.u(viewGroup, (i2 = d.toggle_on_bg))) != null) {
                    i2 = d.toggle_title;
                    DlsTextView dlsTextView = (DlsTextView) c.u(viewGroup, i2);
                    if (dlsTextView != null) {
                        return new in.swiggy.android.widgets.primaryfilters.databinding.a(viewGroup, viewU6, frameLayout, viewU, viewU2, viewU3, frameLayout2, viewU4, viewU5, dlsTextView);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
