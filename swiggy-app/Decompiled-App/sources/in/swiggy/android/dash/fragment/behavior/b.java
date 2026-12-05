package in.swiggy.android.dash.fragment.behavior;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes3.dex */
public interface b extends a {
    /* JADX INFO: renamed from: U0 */
    int getQ();

    void W0(int i2);

    /* JADX INFO: renamed from: i1 */
    int getR();

    default void onAttach(Context context) {
        context.getClass();
        if (!(context instanceof FragmentActivity)) {
            context = null;
        }
        if (context != null) {
            W0(in.swiggy.android.widget.grid.rxcards.view.di.b.A(context.getColor(getR()), (FragmentActivity) context));
        }
    }

    default void onDetach() {
        Context context = getContext();
        if (context != null) {
            if (!(context instanceof FragmentActivity)) {
                context = null;
            }
            if (context != null) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.A(getQ(), (FragmentActivity) context);
            }
        }
    }
}
