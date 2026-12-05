package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f231a;
    public final /* synthetic */ e b;

    public d(e eVar, h hVar) {
        this.b = eVar;
        this.f231a = hVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        e eVar = this.b;
        DialogInterface.OnClickListener onClickListener = eVar.n;
        h hVar = this.f231a;
        onClickListener.onClick(hVar.b, i2);
        if (eVar.p) {
            return;
        }
        hVar.b.dismiss();
    }
}
