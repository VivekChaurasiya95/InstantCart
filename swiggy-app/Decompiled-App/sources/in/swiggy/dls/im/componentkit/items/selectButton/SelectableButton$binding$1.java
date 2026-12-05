package in.swiggy.dls.im.componentkit.items.selectButton;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.d;
import in.swiggy.dls.im.componentkit.databinding.k;
import in.swiggy.dls.im.componentkit.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class SelectableButton$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, k> {
    public static final SelectableButton$binding$1 b = new SelectableButton$binding$1(2, k.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/im/componentkit/databinding/ImCkSelectableButtonBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(e.im_ck_selectable_button, viewGroup);
        int i2 = d.btn_text;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsTextView != null) {
            i2 = d.button_container;
            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
            if (frameLayout != null) {
                i2 = d.icon;
                DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsIcon != null) {
                    return new k(viewGroup, dlsTextView, frameLayout, dlsIcon);
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
