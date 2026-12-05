package com.wibmo.threeds2.sdk.ui;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27257a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i2) {
        this.f27257a = i2;
        this.b = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i2 = this.f27257a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                com.google.android.gms.dynamic.d dVar = (com.google.android.gms.dynamic.d) obj;
                if (editable != null) {
                    dVar.s(editable.toString());
                }
                break;
            case 1:
                editable.getClass();
                int length = editable.length();
                in.swiggy.android.customisationsheets.sheets.viewmodels.c cVar = (in.swiggy.android.customisationsheets.sheets.viewmodels.c) obj;
                int i3 = cVar.b;
                MutableLiveData mutableLiveData = cVar.f39230e;
                if (length <= 0) {
                    cVar.a(0);
                    mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.customisationsheets.utils.i(i3, 0)));
                } else {
                    try {
                        int i4 = Integer.parseInt(editable.toString());
                        cVar.a(i4);
                        mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.customisationsheets.utils.i(i3, i4)));
                    } catch (NumberFormatException unused) {
                        return;
                    }
                }
                break;
            case 2:
            case 3:
                break;
            default:
                ((in.swiggy.android.nux.databinding.n) ((org.jose4j.jwa.e) obj).b).z.setSelection(editable != null ? editable.length() : 0);
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5 = this.f27257a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        String string;
        int i5 = this.f27257a;
        Object obj = this.b;
        switch (i5) {
            case 2:
                in.swiggy.android.feature.search.facets.a aVar = ((in.swiggy.android.dls.filterchip.inline.c) obj).f45100e;
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = "";
                }
                aVar.invoke(string);
                break;
            case 3:
                androidx.databinding.i iVar = (androidx.databinding.i) obj;
                if (iVar != null) {
                    iVar.b();
                }
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void d(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void e(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void f(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void g(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void h(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void i(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void j(int i2, int i3, int i4, CharSequence charSequence) {
    }
}
