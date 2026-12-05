package in.swiggy.android.view;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import coil.request.u;
import in.swiggy.android.commonsFeature.views.CommonCroutonView;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends com.google.android.material.snackbar.l {
    public int t;
    public final CommonCroutonView u;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public l(ViewGroup viewGroup, View view, u uVar, Boolean bool) {
        super(viewGroup.getContext(), viewGroup, view, uVar);
        this.t = 0;
        com.google.android.material.snackbar.k kVar = this.f22417c;
        kVar.setBackgroundResource(R.color.transparent);
        kVar.setPadding(0, 0, 0, 0);
        kVar.setClickable(false);
        in.swiggy.android.nux.loginlimit.h.d0(kVar.getContext());
        this.u = (CommonCroutonView) view.findViewById(in.swiggy.android.commonsFeature.c.crouton_view);
        com.google.android.material.snackbar.k kVar2 = this.f22417c;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kVar2.getLayoutParams();
        marginLayoutParams.setMargins(0, 0, 0, 0);
        kVar2.getLayoutParams().width = -1;
        kVar2.setLayoutParams(marginLayoutParams);
        if (bool.booleanValue()) {
            return;
        }
        kVar2.setBackgroundResource(in.swiggy.android.commonsui.ui.h.snackbar_drawable);
    }

    public static ViewGroup k(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }
}
