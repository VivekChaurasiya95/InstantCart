package in.swiggy.android.viewmodelfactoryutils;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.commonsui.view.illustration.m;
import in.swiggy.android.commonsui.view.illustration.o;
import in.swiggy.android.food.pageviewmodels.u;
import in.swiggy.android.tejas.r;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class f extends in.swiggy.android.commonsui.ui.base.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f68432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f68433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f68434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f68435j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ObservableField f68438m;
    public MutableLiveData n;
    public ObservableInt o;
    public ObservableInt p;
    public ObservableInt q;
    public o r;
    public in.swiggy.android.mvvm.services.k s;
    public SharedPreferences t;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68431f = in.swiggy.android.commonsui.ui.h.image_placeholder;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e0 f68436k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u f68437l = null;

    public f(int i2, String str) {
        Boolean bool = Boolean.FALSE;
        this.f68438m = new ObservableField(bool);
        this.n = new MutableLiveData(bool);
        this.o = new ObservableInt(8);
        this.p = new ObservableInt(-1);
        this.q = new ObservableInt(-1);
        X3(i2, str, null, null, null);
    }

    public final int V3() {
        return com.bumptech.glide.d.a0(this.f68434i) ? 8 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        if (r12 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
    
        r5 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009e, code lost:
    
        if (r12 == null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W3(int i2, e0 e0Var, String str) {
        String str2;
        String str3;
        String str4;
        int i3;
        m mVar;
        int i4 = in.swiggy.android.commonsui.ui.h.connection_error;
        String string = this.s.getString(n.misc_error_title);
        String string2 = this.s.getString(n.misc_error_message);
        String string3 = this.s.getString(n.retry);
        MutableLiveData mutableLiveData = this.n;
        mutableLiveData.setValue(Boolean.FALSE);
        if (i2 != 0) {
            if (i2 == 1) {
                i4 = in.swiggy.android.commonsui.ui.h.throttle;
                string = this.s.getString(n.we_ll_be_back_shortly);
                string2 = this.s.getString(n.ovens_loaded_with_bake);
            } else if (i2 != 3) {
                if (i2 == 4) {
                    String string4 = this.t.getString("error_messages_v2", "");
                    m mVar2 = in.swiggy.android.constants.e.f39053a;
                    in.swiggy.android.commonsui.view.illustration.n nVarA = this.r.a(r.ERROR_CODE_THROTTLE, string4, in.swiggy.android.constants.e.a(str));
                    if (nVarA != null && (mVar = nVarA.f32856a) != null) {
                        mVar2 = mVar;
                    }
                    int i5 = in.swiggy.android.commonsui.ui.h.throttle;
                    string = mVar2.b;
                    List list = mVar2.f32855e;
                    string2 = mVar2.f32853c;
                    boolean z = list != null && list.stream().anyMatch(new com.newrelic.agent.android.aei.d(2));
                    if (list == null || !z) {
                        i3 = i5;
                        str3 = string2;
                        str2 = "";
                        str4 = string;
                    } else {
                        i3 = i5;
                    }
                }
                str4 = string;
                str3 = string2;
                str2 = string3;
            } else {
                i4 = in.swiggy.android.commonsui.ui.h.throttle;
                mutableLiveData.setValue(Boolean.TRUE);
            }
            X3(i3, str4, str3, str2, e0Var);
        }
        i4 = in.swiggy.android.commonsui.ui.h.connection_error;
        string = this.s.getString(n.connection_error_title);
        string2 = this.s.getString(n.network_not_available_message);
        i3 = i4;
        str4 = string;
        str3 = string2;
        str2 = string3;
        X3(i3, str4, str3, str2, e0Var);
    }

    public final void X3(int i2, String str, String str2, String str3, e0 e0Var) {
        Y3(new in.swiggy.android.commonsui.model.c(i2), str, str2, str3, e0Var);
        this.f68435j = null;
        U3(6);
        U3(10);
        boolean zE0 = com.bumptech.glide.d.e0(null);
        ObservableInt observableInt = this.o;
        if (zE0) {
            observableInt.f(0);
        } else {
            observableInt.f(8);
        }
        U3(212);
    }

    public final void Y3(in.swiggy.android.commonsui.model.c cVar, String str, String str2, String str3, e0 e0Var) {
        this.f68431f = cVar.f32300e;
        U3(49);
        this.f68432g = str;
        this.f68433h = str2;
        this.f68434i = str3;
        this.f68436k = e0Var;
        this.f68435j = "";
        U3(102);
        U3(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS);
        U3(45);
        U3(9);
        U3(7);
        U3(5);
        U3(8);
        boolean zE0 = com.bumptech.glide.d.e0(null);
        ObservableInt observableInt = this.o;
        if (zE0) {
            observableInt.f(0);
        } else {
            observableInt.f(8);
        }
        U3(212);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
    }
}
