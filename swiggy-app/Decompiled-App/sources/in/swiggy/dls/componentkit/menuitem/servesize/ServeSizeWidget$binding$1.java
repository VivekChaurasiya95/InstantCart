package in.swiggy.dls.componentkit.menuitem.servesize;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.appevents.c;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.i2;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ServeSizeWidget$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, i2> {
    public static final ServeSizeWidget$binding$1 b = new ServeSizeWidget$binding$1(2, i2.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkServeSizeWidgetBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_serve_size_widget, viewGroup);
        int i2 = g.serve_size_container;
        if (((ConstraintLayout) c.u(viewGroup, i2)) != null) {
            i2 = g.serve_size_dropdown_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) c.u(viewGroup, i2);
            if (appCompatImageView != null) {
                i2 = g.serve_size_text;
                DlsTextView dlsTextView = (DlsTextView) c.u(viewGroup, i2);
                if (dlsTextView != null) {
                    return new i2(viewGroup, appCompatImageView, dlsTextView);
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
