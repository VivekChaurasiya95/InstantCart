package in.swiggy.android.repositories.saveablecontexts;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.address.model.AddressSortingWeight;
import in.swiggy.android.tejas.feature.user.a0;
import in.swiggy.android.tejas.feature.user.c0;
import in.swiggy.android.tejas.feature.user.enums.SuperVersion;
import in.swiggy.android.tejas.feature.user.m;
import in.swiggy.android.tejas.feature.user.o;
import in.swiggy.android.tejas.oldapi.network.responses.k0;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.collections.EmptyList;
import kotlin.collections.e0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public class f extends in.swiggy.android.swiggylocation.persistable.a implements in.swiggy.android.repositories.interfaces.a {
    public static final Pattern W = Pattern.compile("\\b\\d{6}\\b");
    public static final String X = f.class.getSimpleName();
    public static final AddressSortingWeight Y = new AddressSortingWeight(Double.valueOf(0.9d), Double.valueOf(0.1d));

    @SerializedName("migrationDone")
    private boolean A;

    @SerializedName("swiggyPayEnabled")
    private boolean B;

    @SerializedName("address_sort")
    private AddressSortingWeight C;

    @SerializedName("defaulting_type")
    private int D;

    @SerializedName("proximity_weight")
    private Double E;

    @SerializedName("comm_subscription_data")
    public in.swiggy.android.tejas.feature.user.c F;
    public transient boolean G;
    public transient boolean H;

    @SerializedName("user_blocked_code")
    private int I;

    @SerializedName("did_defaulting_logic_run")
    private boolean J;

    @SerializedName("user_super_data")
    private a0 K;

    @SerializedName("unboxing_data_response")
    private m L;
    public final transient in.swiggy.android.commons.utils.a M;
    public final transient in.swiggy.android.repositories.address.a N;
    public final transient io.reactivex.processors.c O;
    public final transient io.reactivex.processors.c P;
    public final transient io.reactivex.processors.c Q;
    public final transient io.reactivex.processors.c R;
    public final transient io.reactivex.subjects.c S;
    public final transient io.reactivex.processors.c T;
    public final transient io.reactivex.processors.c U;
    public final transient ArrayList V;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("userName")
    private String f62841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("phoneNumber")
    private String f62842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName(RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE)
    private String f62843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("internationalNumber")
    private String f62844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("email")
    private String f62845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("customerId")
    private String f62846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("addressList")
    private List<Address> f62847i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("row_presentation_details")
    private List<k0> f62848j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SerializedName("userType")
    private String f62849k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SerializedName(CTAData.TYPE_REFERRAL)
    private String f62850l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SerializedName("mobileVerified")
    private String f62851m;

    @SerializedName("emailVerified")
    private String n;

    @SerializedName("tid")
    private String o;

    @SerializedName(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN)
    private String p;

    @SerializedName("swuid")
    private String q;

    @SerializedName("sessionId")
    private String r;

    @SerializedName("journeyId")
    private String s;

    @SerializedName("p_segment_id")
    private String t;

    @SerializedName("userSuperDetails")
    private c0 u;

    @SerializedName("authToken")
    private String v;

    @SerializedName("recent_searches_explore")
    private LinkedList<String> w;

    @SerializedName("smsCode")
    private String x;

    @SerializedName("recentSearches")
    private LinkedList<in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b> y;

    @SerializedName("addressClickedCountMap")
    private HashMap<String, Integer> z;

    /* JADX WARN: Code duplicated, block: B:11:0x0104  */
    public f(Application application, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.repositories.address.a aVar2) {
        super(application);
        this.f62847i = Collections.synchronizedList(new ArrayList());
        this.f62848j = Collections.synchronizedList(new ArrayList());
        this.f62849k = "NOT_SUPER";
        this.f62850l = "";
        this.r = "";
        this.s = "";
        this.w = new LinkedList<>();
        this.y = new LinkedList<>();
        this.z = new HashMap<>();
        this.C = Y;
        this.G = false;
        this.H = false;
        this.I = -1;
        this.J = false;
        this.O = new io.reactivex.processors.c();
        this.P = new io.reactivex.processors.c();
        this.Q = new io.reactivex.processors.c();
        this.R = new io.reactivex.processors.c();
        this.S = new io.reactivex.subjects.c();
        this.T = new io.reactivex.processors.c();
        this.U = new io.reactivex.processors.c();
        this.V = new ArrayList();
        this.N = aVar2;
        f fVar = (f) e(f.class);
        if (fVar != null) {
            boolean z = fVar.A;
            this.A = z;
            if (z) {
                this.f62845g = fVar.f62845g;
                this.f62841c = fVar.f62841c;
                this.f62842d = fVar.f62842d;
                this.f62843e = fVar.f62843e;
                this.f62844f = fVar.f62844f;
                this.o = fVar.o;
                this.p = fVar.p;
                this.v = fVar.v;
                this.f62846h = fVar.f62846h;
                this.f62847i = fVar.f62847i;
                this.y = fVar.y;
                this.r = fVar.r;
                this.f62849k = fVar.f62849k;
                this.f62850l = fVar.f62850l;
                this.f62851m = fVar.f62851m;
                this.n = fVar.n;
                this.q = fVar.q;
                this.t = fVar.t;
                this.K = fVar.K;
            } else {
                b bVar = (b) e(b.class);
                this.A = true;
                if (bVar == null || !bVar.p()) {
                    this.f62845g = fVar.f62845g;
                    this.f62841c = fVar.f62841c;
                    this.f62842d = fVar.f62842d;
                    this.f62843e = fVar.f62843e;
                    this.f62844f = fVar.f62844f;
                    this.o = fVar.o;
                    this.p = fVar.p;
                    this.v = fVar.v;
                    this.f62846h = fVar.f62846h;
                    this.f62847i = fVar.f62847i;
                    this.y = fVar.y;
                    this.r = fVar.r;
                    this.f62849k = fVar.f62849k;
                    this.f62850l = fVar.f62850l;
                    this.f62851m = fVar.f62851m;
                    this.n = fVar.n;
                    this.q = fVar.q;
                    this.t = fVar.t;
                    this.K = fVar.K;
                } else {
                    this.f62845g = bVar.getEmail();
                    this.f62841c = bVar.getName();
                    this.f62842d = bVar.getPhoneNumber();
                    this.o = bVar.getTid();
                    this.p = bVar.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.SHARED_PREFERENCE_ITEM_TOKEN java.lang.String();
                    this.v = bVar.getAuthToken();
                    this.f62846h = bVar.getCustomerId();
                    this.f62847i = bVar.getAddressList();
                    this.y = bVar.getRecentSearches();
                    this.r = bVar.getSessionId();
                    this.f62849k = bVar.getUserType();
                    this.f62850l = bVar.getIn.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData.TYPE_REFERRAL java.lang.String();
                    this.f62851m = bVar.getMobileVerified();
                    this.n = bVar.getEmailVerified();
                    this.q = bVar.getSwuid();
                }
            }
            LinkedList<String> linkedList = fVar.w;
            if (linkedList == null) {
                this.w = new LinkedList<>();
            } else {
                this.w = linkedList;
            }
            HashMap<String, Integer> map = fVar.z;
            if (map == null) {
                this.z = new HashMap<>();
            } else {
                this.z = map;
            }
            if (this.w == null) {
                this.w = new LinkedList<>();
            }
            if (this.y == null) {
                this.y = new LinkedList<>();
            }
            List<Address> list = this.f62847i;
            if (list == null) {
                this.f62847i = new ArrayList();
            } else {
                synchronized (list) {
                    try {
                        for (Address address : this.f62847i) {
                            address.t();
                            if (address.t().isEmpty()) {
                                address.x0("Other");
                            }
                            address.y0(address.p());
                        }
                        Collections.sort(this.f62847i);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (this.u == null) {
                this.u = fVar.u;
            }
            this.B = fVar.B;
            AddressSortingWeight addressSortingWeight = fVar.C;
            if (addressSortingWeight != null) {
                this.C = addressSortingWeight;
                t0(fVar.C);
            }
            this.F = fVar.F;
            a0();
            if (!this.f62847i.isEmpty()) {
                in.swiggy.android.repositories.address.a aVar3 = this.N;
                List<Address> list2 = this.f62847i;
                if (list2 == null) {
                    aVar3.getClass();
                } else {
                    aVar3.f62734h = list2;
                    aVar3.f();
                }
                this.f62847i = new ArrayList();
                f();
            }
        } else {
            w.o(X, "No user class to load");
        }
        this.M = aVar;
    }

    public static /* synthetic */ int h(f fVar, Address address, Address address2) {
        Integer num = fVar.z.get(address.getId());
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = fVar.z.get(address2.getId());
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        if (iIntValue < iIntValue2) {
            return 1;
        }
        return iIntValue > iIntValue2 ? -1 : 0;
    }

    public final String A() {
        return this.s;
    }

    public final String B() {
        return this.f62841c;
    }

    public final String C() {
        return this.t;
    }

    public final String D() {
        return this.f62842d;
    }

    public final LinkedList E() {
        return this.y;
    }

    public final List F() {
        return this.f62848j;
    }

    public final String G() {
        return this.r;
    }

    public final List H() {
        return this.K.getSuperStates();
    }

    public final a0 I() {
        return this.K;
    }

    public final String J() {
        SharedPreferences sharedPreferencesF;
        in.swiggy.android.commons.utils.a aVar = this.M;
        if (com.bumptech.glide.d.e0(((in.swiggy.android.dependencyconfig.d) aVar).c())) {
            return ((in.swiggy.android.dependencyconfig.d) aVar).c();
        }
        if (!k()) {
            Context context = this.f64792a;
            if (context != null) {
                sharedPreferencesF = in.swiggy.android.feature.logout.a.F(context.getApplicationContext());
                this.q = sharedPreferencesF.getString("swuid", "");
                a0();
            } else {
                sharedPreferencesF = null;
            }
            String str = this.q;
            if ((str == null || str.isEmpty()) && context != null) {
                this.q = Settings.Secure.getString(context.getContentResolver(), "android_id");
                a0();
            }
            String str2 = this.q;
            if (str2 == null || str2.trim().isEmpty()) {
                this.q = UUID.randomUUID().toString();
                a0();
            }
            if (sharedPreferencesF != null) {
                sharedPreferencesF.edit().putString("swuid", this.q).apply();
            }
        }
        return this.q;
    }

    public final String K() {
        return this.o;
    }

    public final String L() {
        String str = this.p;
        return str == null ? "" : str;
    }

    public final m M() {
        return this.L;
    }

    public final String N() {
        return this.f62849k;
    }

    public final boolean O() {
        return this.L != null;
    }

    public final Boolean P() {
        String str = this.f62849k;
        if (str != null) {
            return Boolean.valueOf(str.equals(in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG));
        }
        return null;
    }

    public final Boolean Q() {
        boolean z = false;
        if (W()) {
            a0 a0Var = this.K;
            if ((a0Var == null || a0Var.getSuperType() == null || !this.K.getSuperType().equals("BLACK")) ? false : true) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public final Boolean R() {
        String str = this.f62849k;
        if (str != null) {
            return Boolean.valueOf(str.equals("WAS_SUPER"));
        }
        return null;
    }

    public final boolean S() {
        String str = this.f62844f;
        return (str == null || n0.B(str)) ? false : true;
    }

    public final boolean T() {
        return l() && !TextUtils.isEmpty(this.p);
    }

    public final Boolean U() {
        String str = this.f62849k;
        if (str != null) {
            return Boolean.valueOf(str.equals("NOT_SUPER"));
        }
        return null;
    }

    public final boolean V() {
        if (W()) {
            a0 a0Var = this.K;
            if ((a0Var == null || a0Var.getUserStatus() == null || !this.K.getUserStatus().equals(in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG)) ? false : true) {
                return true;
            }
        }
        return false;
    }

    public final boolean W() {
        a0 a0Var = this.K;
        return (a0Var == null || a0Var.getCta() == null || this.K.getCta().getLink() == null || this.K.getCta().getLink().isEmpty()) ? false : true;
    }

    public final Boolean X() {
        a0 a0Var = this.K;
        return Boolean.valueOf(((a0Var == null || a0Var.getSuperVersion() == null) ? SuperVersion.DEFAULT.name() : this.K.getSuperVersion()).equals(SuperVersion.SUPER_V3.name()));
    }

    public final boolean Y() {
        return this.B;
    }

    public final boolean Z() {
        return in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG.equals(this.f62849k);
    }

    @Override // in.swiggy.android.swiggylocation.persistable.a
    public final String a() {
        return X;
    }

    public final void a0() {
        Iterator it = this.V.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.analytics_sdk.e) it.next()).a();
        }
    }

    @Override // in.swiggy.android.swiggylocation.persistable.a
    public final Object b() {
        return this;
    }

    public final void b0(List list) {
        if (list != null) {
            this.N.e(list);
        }
    }

    @Override // in.swiggy.android.swiggylocation.persistable.a
    public final String c() {
        return LogSubCategory.Action.USER;
    }

    public final void c0() {
        this.G = false;
        this.Q.t(Boolean.FALSE);
        this.I = -1;
    }

    public final void d0(String str) {
        this.v = str;
    }

    public final void e0() {
        this.J = false;
    }

    public final void f0(String str) {
        this.s = str;
    }

    @Override // in.swiggy.android.swiggylocation.persistable.a
    public final void g() {
        s0();
    }

    public final void g0(Address address) {
        Integer num = this.z.get(address.getId());
        this.z.put(address.getId(), Integer.valueOf(((num != null ? num.intValue() : 0) + 1) % 100));
    }

    public final void h0(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (!Character.isWhitespace(str.charAt(i2))) {
                String str2 = this.t;
                if (str2 == null || !str2.equals(str)) {
                    this.t = str;
                    f();
                    return;
                }
                return;
            }
        }
    }

    public final void i(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar) {
        if (this.y == null) {
            this.y = new LinkedList<>();
        }
        for (in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar2 : this.y) {
            if (bVar2.getPlaceId() != null && bVar2.getPlaceId().equals(bVar.getPlaceId())) {
                return;
            }
            in.swiggy.android.tejas.feature.google.googlereversegeocode.model.e eVarF = bVar2.getGeometry();
            in.swiggy.android.tejas.feature.google.googlereversegeocode.model.e eVarF2 = bVar.getGeometry();
            if (eVarF != null && eVarF2 != null) {
                in.swiggy.android.tejas.feature.google.googlereversegeocode.model.g gVarA = eVarF.getLocation();
                in.swiggy.android.tejas.feature.google.googlereversegeocode.model.g gVarA2 = eVarF2.getLocation();
                if (gVarA != null && gVarA2 != null) {
                    Location location = new Location("");
                    location.setLatitude(gVarA.getLatitude());
                    location.setLongitude(gVarA.getLongitude());
                    Location location2 = new Location("");
                    location2.setLatitude(gVarA2.getLatitude());
                    location2.setLongitude(gVarA2.getLongitude());
                    if (l.A(location, location2)) {
                        return;
                    }
                }
            }
        }
        if (this.y.size() == 10) {
            LinkedList<in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b> linkedList = this.y;
            linkedList.remove(linkedList.size() - 1);
        }
        this.y.add(0, bVar);
        f();
    }

    public final String i0(String str) {
        this.f62842d = str;
        return str;
    }

    public final boolean j() {
        return !TextUtils.isEmpty(this.v);
    }

    public final void j0(String str) {
        this.r = str;
        a0();
    }

    public final boolean k() {
        return !TextUtils.isEmpty(this.q);
    }

    public final void k0(in.swiggy.android.tejas.commons.api.models.a aVar) {
        if (aVar == null || aVar.getData() == null) {
            return;
        }
        m0 m0Var = (m0) aVar.getData();
        this.f62841c = m0Var.mName;
        this.f62845g = m0Var.mEmail;
        this.f62842d = m0Var.mPhoneNumber;
        this.f62848j = m0Var.rowData;
        this.f62844f = m0Var.internationalNumber;
        this.f62843e = m0Var.countryCode;
        this.o = aVar.getTid();
        this.p = m0Var.mToken;
        this.f62846h = m0Var.mCustomerId;
        this.f62850l = m0Var.mReferralCode;
        this.f62851m = m0Var.mMobileVerified;
        this.n = m0Var.mEmailVerified;
        AddressSortingWeight addressSortingWeight = m0Var.addressSortingWeight;
        if (addressSortingWeight != null) {
            this.C = addressSortingWeight;
            t0(addressSortingWeight);
        }
        a0 a0Var = m0Var.mSuperData;
        this.K = a0Var;
        this.F = m0Var.communicationSubscriptionData;
        this.L = m0Var.unBoxingDataResponse;
        if (a0Var == null || a0Var.getUserStatus() == null) {
            this.f62849k = "NOT_SUPER";
        } else {
            this.f62849k = this.K.getUserStatus();
        }
        o oVar = m0Var.mOptionalMap;
        if (oVar != null) {
            this.u = oVar.a();
            this.B = oVar.b();
        }
        a0();
        f();
    }

    public final boolean l() {
        return !TextUtils.isEmpty(this.o);
    }

    public final void l0(String str) {
        this.x = str;
    }

    public final void m() {
        this.B = true;
    }

    public final void m0(String str) {
        this.q = str;
        a0();
    }

    public final Address n(String str) {
        in.swiggy.android.repositories.address.a aVar = this.N;
        aVar.getClass();
        str.getClass();
        List list = aVar.f62734h;
        Object obj = null;
        if (list == null) {
            return null;
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            if (Intrinsics.e(((Address) objPrevious).getId(), str)) {
                obj = objPrevious;
                break;
            }
        }
        return (Address) obj;
    }

    public final void n0(String str) {
        this.o = str;
    }

    public final AddressSortingWeight o() {
        return this.C;
    }

    public final void o0(String str) {
        this.p = str;
    }

    public final List p() {
        in.swiggy.android.repositories.address.a aVar = this.N;
        if (aVar.f62734h == null) {
            aVar.a();
        }
        List list = aVar.f62734h;
        return list == null ? EmptyList.f87280a : list;
    }

    public final void p0(int i2) {
        this.I = i2;
        this.G = true;
        this.Q.onNext(Boolean.TRUE);
    }

    public final String q() {
        String str = this.v;
        return str != null ? str : "";
    }

    public final void q0() {
        this.H = true;
        Boolean bool = Boolean.TRUE;
        this.O.onNext(bool);
        this.R.onNext(bool);
    }

    public final int r() {
        return this.I;
    }

    public final void r0() {
        this.f62849k = in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG;
    }

    public final String s() {
        return this.f62843e;
    }

    public final void s0() {
        this.f62842d = "";
        this.f62843e = "";
        this.f62844f = "";
        this.x = "";
        this.f62841c = "";
        this.f62845g = "";
        this.o = "";
        this.p = "";
        this.f62846h = "";
        this.r = "";
        this.n = "";
        this.f62851m = "";
        this.t = "";
        List<Address> list = this.f62847i;
        if (list != null) {
            list.clear();
        }
        in.swiggy.android.repositories.address.a aVar = this.N;
        aVar.f62734h = EmptyList.f87280a;
        SharedPreferences.Editor editorEdit = aVar.d().edit();
        editorEdit.remove("ADDRESS_LIST");
        editorEdit.apply();
        synchronized (aVar.f62735i) {
            HashMap map = aVar.f62736j;
            if (map != null) {
                map.clear();
            }
        }
        SharedPreferences.Editor editorEdit2 = aVar.d().edit();
        editorEdit2.remove("LOCATION_CONTEXT");
        editorEdit2.apply();
        List<k0> list2 = this.f62848j;
        if (list2 != null) {
            list2.clear();
        }
        LinkedList<in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b> linkedList = this.y;
        if (linkedList != null) {
            linkedList.clear();
        }
        LinkedList<String> linkedList2 = this.w;
        if (linkedList2 != null) {
            linkedList2.clear();
        }
        this.H = false;
        io.reactivex.processors.c cVar = this.O;
        Boolean bool = Boolean.FALSE;
        cVar.onNext(bool);
        this.R.onNext(bool);
        this.f62849k = "";
        this.B = false;
        a0();
        super.g();
    }

    public final String t() {
        String str = this.f62846h;
        return str == null ? "" : str;
    }

    public final void t0(AddressSortingWeight addressSortingWeight) {
        if (addressSortingWeight != null) {
            try {
                SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(this.f64792a.getApplicationContext());
                float fFloatValue = this.C.getLocationWeight().floatValue();
                float fFloatValue2 = this.C.getAddressWeight().floatValue();
                float f2 = sharedPreferencesF.getFloat("address_location_sorting_weights", fFloatValue);
                float f3 = sharedPreferencesF.getFloat("address_recency_sorting_weights", fFloatValue2);
                if (fFloatValue == f2 && f3 == fFloatValue2) {
                    return;
                }
                sharedPreferencesF.edit().putFloat("address_location_sorting_weights", fFloatValue).apply();
                sharedPreferencesF.edit().putFloat("address_recency_sorting_weights", fFloatValue2).apply();
            } catch (Exception e2) {
                w.l(X, e2);
            }
        }
    }

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }

    public final String u() {
        in.swiggy.android.commons.utils.a aVar = this.M;
        return com.bumptech.glide.d.e0(((in.swiggy.android.dependencyconfig.d) aVar).c()) ? ((in.swiggy.android.dependencyconfig.d) aVar).c() : this.q;
    }

    public final void u0(Address address) {
        in.swiggy.android.repositories.address.a aVar = this.N;
        aVar.getClass();
        address.getClass();
        List listA = aVar.f62734h;
        if (listA == null) {
            listA = aVar.a();
        }
        Iterator it = listA.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (Intrinsics.e(((Address) it.next()).getId(), address.getId())) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1 || i2 >= listA.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList(listA);
        arrayList.set(i2, address);
        e0.s(arrayList);
        aVar.f62734h = arrayList;
        aVar.f();
        aVar.g(aVar.f62734h);
    }

    public final boolean v() {
        return this.J;
    }

    public final String w() {
        return this.f62845g;
    }

    public final ArrayList x(String str) {
        in.swiggy.android.repositories.address.a aVar = this.N;
        aVar.getClass();
        str.getClass();
        List<Address> listA = aVar.f62734h;
        if (listA == null) {
            listA = aVar.a();
        }
        String strO = o6.o(str);
        ArrayList arrayList = new ArrayList();
        for (Address address : listA) {
            ((in.swiggy.address.utils.c) aVar.f62729c).getClass();
            address.getClass();
            String strConcat = address.J().concat(address.x());
            Locale locale = Locale.getDefault();
            locale.getClass();
            String lowerCase = strConcat.toLowerCase(locale);
            lowerCase.getClass();
            if (StringsKt.K(lowerCase, strO, false)) {
                arrayList.add(address);
            }
        }
        return arrayList;
    }

    public final ArrayList y(String str) {
        String lowerCase = str.toLowerCase();
        ArrayList arrayList = new ArrayList();
        for (in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar : this.y) {
            if (bVar.toString().toLowerCase().contains(lowerCase)) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public final String z() {
        return this.f62844f;
    }
}
