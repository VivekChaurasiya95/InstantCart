package in.swiggy.android.swiggylynx.plugin.contactsplugin;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.work.impl.model.p;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.permission.g;
import in.swiggy.android.permission.h;
import in.swiggy.android.permission.i;
import in.swiggy.android.permission.j;
import in.swiggy.android.swiggylynx.model.address.contacts.GetContactsListRequestPayload;
import kotlin.Result;
import kotlin.k;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f65138a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GetContactsListRequestPayload f65139c;

    public c(m mVar, d dVar, GetContactsListRequestPayload getContactsListRequestPayload) {
        this.f65138a = mVar;
        this.b = dVar;
        this.f65139c = getContactsListRequestPayload;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        j jVar = (j) obj;
        jVar.getClass();
        boolean zEquals = jVar.equals(g.f62162a);
        GetContactsListRequestPayload getContactsListRequestPayload = this.f65139c;
        m mVar = this.f65138a;
        d dVar = this.b;
        if (zEquals) {
            if (mVar.x()) {
                k kVar = Result.b;
                mVar.resumeWith(Boolean.TRUE);
            }
            dVar.f65141d.f62156f.removeObserver(this);
            dVar.f65141d.h();
            d.D(dVar, getContactsListRequestPayload, true);
            return;
        }
        if (!(jVar instanceof h) && !(jVar instanceof i)) {
            if (jVar instanceof in.swiggy.android.permission.f) {
                return;
            }
            p.j();
            return;
        }
        AppCompatActivity appCompatActivity = dVar.b;
        in.swiggy.android.permission.d dVar2 = dVar.f65141d;
        try {
            CustomDialogV4 customDialogV4M = in.swiggy.android.commonsui.ui.fragment.e.M(2, appCompatActivity.getString(in.swiggy.android.swiggylynx.g.contacts_permission_title), appCompatActivity.getString(in.swiggy.android.swiggylynx.g.contacts_permission_message), appCompatActivity.getString(in.swiggy.android.swiggylynx.g.go_to_settings), appCompatActivity.getString(in.swiggy.android.swiggylynx.g.cancel), false, false, true, false, null, null, 31616);
            customDialogV4M.Q = new in.swiggy.android.notificationkit.utils.j(3, dVar, getContactsListRequestPayload, mVar);
            customDialogV4M.R = new in.swiggy.android.dochatbot.databinding.b(mVar, 18);
            in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4M, appCompatActivity.getSupportFragmentManager(), "ContactsPlugin", false);
        } catch (Exception unused) {
            if (mVar.x()) {
                k kVar2 = Result.b;
                mVar.resumeWith(Boolean.FALSE);
            }
        }
        dVar2.f62156f.removeObserver(this);
        dVar2.h();
        d.D(dVar, getContactsListRequestPayload, false);
    }
}
