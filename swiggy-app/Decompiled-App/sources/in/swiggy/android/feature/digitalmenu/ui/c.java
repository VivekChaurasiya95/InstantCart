package in.swiggy.android.feature.digitalmenu.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import defpackage.w;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.databinding.w2;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.reels.e;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f48520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f48521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f48522f;

    public c() {
        this.f48520d = 0;
        this.f48521e = "BUSINESS_LINE_REGULAR";
        this.f48522f = new d(this, new in.swiggy.android.dls.filterchip.dropdown.c(2));
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        switch (this.f48520d) {
            case 0:
                return ((d) this.f48522f).f11413f.size();
            default:
                return ((List) this.f48522f).size();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public void m(RecyclerView recyclerView) {
        int i2 = this.f48520d;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        CharSequence charSequence;
        switch (this.f48520d) {
            case 0:
                in.swiggy.android.mxn.feature.reels.a aVar = (in.swiggy.android.mxn.feature.reels.a) ((d) this.f48522f).f11413f.get(i2);
                if (w1Var instanceof b) {
                    if (aVar instanceof in.swiggy.android.reels.viewmodel.b) {
                        in.swiggy.android.reels.viewmodel.b bVar = (in.swiggy.android.reels.viewmodel.b) aVar;
                        bVar.z.f(0);
                        b bVar2 = (b) w1Var;
                        bVar2.u.w.setDataModel((e) bVar.k());
                        bVar2.a(false);
                    }
                    break;
                } else if ((w1Var instanceof a) && (aVar instanceof in.swiggy.android.mxn.feature.reels.d)) {
                    a aVar2 = (a) w1Var;
                    aVar2.u.w.setDataModel(((in.swiggy.android.mxn.feature.reels.d) aVar).j(false));
                    aVar2.a(false);
                    break;
                }
                break;
            default:
                in.swiggy.dls.componentkit.ticket.a aVar3 = (in.swiggy.dls.componentkit.ticket.a) w1Var;
                DlsTextView dlsTextView = aVar3.u.w;
                c cVar = aVar3.v;
                List list = (List) cVar.f48522f;
                String str = cVar.f48521e;
                if (i2 == list.size() - 1) {
                    String strK = w.k("  ", str);
                    String str2 = list.get(i2) + strK;
                    SpannableString spannableString = new SpannableString(list.get(i2) + "  " + str);
                    Context context = dlsTextView.getContext();
                    context.getClass();
                    spannableString.setSpan(new ForegroundColorSpan(in.swiggy.android.feature.logout.a.g0(context, TextColor.TEXT_COLOR_MED_EMPHASIS.getColorAttr())), StringsKt.R(str2, strK, 0, false, 6), strK.length() + StringsKt.R(str2, strK, 0, false, 6), 33);
                    charSequence = spannableString;
                } else {
                    charSequence = (CharSequence) list.get(i2);
                }
                dlsTextView.setText(charSequence);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        switch (this.f48520d) {
            case 0:
                if (Intrinsics.e(this.f48521e, "BUSINESS_LINE_REGULAR")) {
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                    int i3 = in.swiggy.android.reels.databinding.c.y;
                    DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
                    in.swiggy.android.reels.databinding.c cVar = (in.swiggy.android.reels.databinding.c) z.s(layoutInflaterFrom, in.swiggy.android.reels.d.item_food_reels, viewGroup, false, null);
                    cVar.getClass();
                    return new a(this, cVar);
                }
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(viewGroup.getContext());
                int i4 = in.swiggy.android.reels.databinding.d.y;
                DataBinderMapperImpl dataBinderMapperImpl2 = h.f10124a;
                in.swiggy.android.reels.databinding.d dVar = (in.swiggy.android.reels.databinding.d) z.s(layoutInflaterFrom2, in.swiggy.android.reels.d.item_reels, viewGroup, false, null);
                dVar.getClass();
                return new b(this, dVar);
            default:
                w2 w2Var = (w2) h.d(LayoutInflater.from(new androidx.appcompat.view.d(viewGroup.getContext(), q.Theme_Swiggy_Storefront_Light)), i.item_offer_detail, viewGroup, false, null);
                w2Var.getClass();
                return new in.swiggy.dls.componentkit.ticket.a(this, w2Var);
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public void q(RecyclerView recyclerView) {
        int i2 = this.f48520d;
    }

    public c(List list, String str) {
        this.f48520d = 1;
        list.getClass();
        this.f48522f = list;
        this.f48521e = str;
    }

    private final void w(RecyclerView recyclerView) {
    }

    private final void x(RecyclerView recyclerView) {
    }
}
