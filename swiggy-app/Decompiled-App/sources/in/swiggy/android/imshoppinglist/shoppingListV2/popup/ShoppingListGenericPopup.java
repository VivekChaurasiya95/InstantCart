package in.swiggy.android.imshoppinglist.shoppingListV2.popup;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import in.swiggy.android.commonsui.ui.arch.BaseDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/imshoppinglist/shoppingListV2/popup/ShoppingListGenericPopup;", "Lin/swiggy/android/commonsui/ui/arch/BaseDialogFragment;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/popup/l;", "Lin/swiggy/android/imshoppinglist/databinding/d;", "<init>", "()V", "com/google/android/play/core/splitinstall/o", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListGenericPopup extends BaseDialogFragment<l, in.swiggy.android.imshoppinglist.databinding.d> {
    public static final /* synthetic */ int p0 = 0;

    public ShoppingListGenericPopup() {
        super(in.swiggy.android.imshoppinglist.e.dialog_generic_shopping_list, q.a(l.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dagger.android.support.DaggerDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        k kVar;
        context.getClass();
        super.onAttach(context);
        l lVar = (l) v1();
        if (context instanceof k) {
            lVar.getClass();
            kVar = (k) context;
        } else {
            kVar = null;
        }
        lVar.f53177d = kVar;
        l lVar2 = (l) v1();
        Bundle arguments = getArguments();
        if (arguments == null) {
            lVar2.getClass();
            return;
        }
        lVar2.f53178e.f(arguments.getString("arg_header_text", ""));
        lVar2.f53179f.f(arguments.getString("arg_description_text", ""));
        lVar2.f53180g.f(arguments.getString("arg_primary_button_text", ""));
        lVar2.f53181h.f(arguments.getString("arg_secondary_button_text", ""));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseDialogFragment
    public final void z1(Window window) {
        window.setBackgroundDrawable(new ColorDrawable(0));
    }
}
