package in.swiggy.android.referral;

import android.util.Base64;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.d f62635a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f62636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f62637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f62638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f62639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f62640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f62641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f62642i;

    public o(in.swiggy.android.commoninterfaces.d dVar) {
        dVar.getClass();
        this.f62635a = dVar;
        this.f62637d = new ArrayList();
        this.f62641h = "";
    }

    public final List a() {
        List list = this.f62636c;
        if (list == null) {
            return null;
        }
        int size = list.size();
        int i2 = this.f62640g;
        if (size < 50) {
            this.f62639f = i2;
            int size2 = list.size();
            this.f62640g = size2;
            this.f62638e--;
            return list.subList(this.f62639f, size2);
        }
        this.f62639f = i2;
        int size3 = this.f62638e > 0 ? i2 + 50 : list.size();
        this.f62640g = size3;
        this.f62638e--;
        List listSubList = list.subList(this.f62639f, size3);
        if (listSubList.isEmpty()) {
            return null;
        }
        return listSubList;
    }

    public final void b(List list, int i2, int i3, int i4, List list2, boolean z) {
        list2.getClass();
        this.f62636c = list;
        this.f62639f = i2;
        this.f62640g = i3;
        this.f62638e = i4;
        this.b = z;
        this.f62637d = new ArrayList(list2);
    }

    @Override // in.swiggy.android.referral.d
    public final void h0(in.swiggy.android.tejas.feature.referral.model.b bVar, List list, Function0 function0, Function0 function1, boolean z, Function1 function2) {
        String str;
        list.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List contactList = bVar.getContactList();
        if (contactList != null) {
            Iterator it = contactList.iterator();
            while (it.hasNext()) {
                String mobile = ((in.swiggy.android.tejas.feature.referral.model.a) it.next()).getMobile();
                this.f62635a.getClass();
                mobile.getClass();
                Charset charset = Charsets.UTF_8;
                byte[] bytes = "a27ac45e94e1cb7b655573f6f1b86638".getBytes(charset);
                bytes.getClass();
                SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, CLConstants.AES_KEY_VAULT_KEY);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                byte[] bArrDecode = Base64.decode(mobile, 0);
                bArrDecode.getClass();
                byte[] bArrCopyOf = Arrays.copyOf(bArrDecode, 12);
                byte[] bArrJ = kotlin.collections.u.j(12, bArrDecode, bArrDecode.length);
                cipher.init(2, secretKeySpec, new GCMParameterSpec(128, bArrCopyOf));
                try {
                    byte[] bArrDoFinal = cipher.doFinal(bArrJ);
                    bArrDoFinal.getClass();
                    str = new String(bArrDoFinal, charset);
                } catch (Exception unused) {
                    str = "";
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((in.swiggy.android.composer.feature.referral.data.b) obj).b.equals(str)) {
                        arrayList.add(obj);
                    }
                }
                linkedHashSet.addAll(arrayList);
            }
        }
        if (!z) {
            this.f62637d.addAll(linkedHashSet);
        }
        if (this.b) {
            function2.invoke(new ArrayList(linkedHashSet));
        } else if (this.f62637d.size() >= this.f62642i || this.f62638e < 0) {
            function1.invoke();
        } else {
            function0.invoke();
        }
    }
}
