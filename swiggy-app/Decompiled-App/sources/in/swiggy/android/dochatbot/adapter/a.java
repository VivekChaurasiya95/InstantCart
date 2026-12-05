package in.swiggy.android.dochatbot.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.recyclerview.widget.k0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.filterchip.dropdown.c;
import in.swiggy.android.dochatbot.databinding.e;
import in.swiggy.android.dochatbot.model.d;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f45514e;

    public a(int i2) {
        super(new c(1));
        this.f45514e = i2;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        b bVar = (b) w1Var;
        Object objW = w(i2);
        objW.getClass();
        d dVar = (d) objW;
        e eVar = bVar.v;
        eVar.x.setText(dVar.f45537a);
        eVar.w.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(5, bVar, dVar));
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i3 = e.y;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        e eVar = (e) z.s(layoutInflaterFrom, in.swiggy.android.dochatbot.e.bot_prompt_suggestion_item, viewGroup, false, null);
        eVar.getClass();
        return new b(this.f45514e, eVar);
    }
}
