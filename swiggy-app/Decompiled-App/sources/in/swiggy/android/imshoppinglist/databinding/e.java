package in.swiggy.android.imshoppinglist.databinding;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.SwiggyTextInputLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyEditText;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e extends z {
    public final SwiggyCommonRecyclerView A;
    public final ComposeView B;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.j C;
    public final SwiggyEditText w;
    public final SwiggyTextInputLayout x;
    public final DlsTextView y;
    public final SwiggyCommonRecyclerView z;

    public e(androidx.databinding.g gVar, View view, SwiggyEditText swiggyEditText, SwiggyTextInputLayout swiggyTextInputLayout, DlsTextView dlsTextView, SwiggyCommonRecyclerView swiggyCommonRecyclerView, SwiggyCommonRecyclerView swiggyCommonRecyclerView2, ComposeView composeView) {
        super(6, view, gVar);
        this.w = swiggyEditText;
        this.x = swiggyTextInputLayout;
        this.y = dlsTextView;
        this.z = swiggyCommonRecyclerView;
        this.A = swiggyCommonRecyclerView2;
        this.B = composeView;
    }
}
