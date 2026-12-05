package in.swiggy.android.repositories.cart.data;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.oldapi.models.cart.f1;
import in.swiggy.android.tejas.oldapi.models.cart.i;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.tejas.oldapi.network.responses.e0;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {

    @SerializedName("selected_drop_off_instruction_ids")
    public List<String> B;

    @SerializedName("is_away_location")
    public boolean C;

    @SerializedName("should_refresh_menu")
    public Boolean E;

    @SerializedName("delivery_type_opt_in")
    public Boolean F;

    @SerializedName("isIrctcCart")
    public Boolean G;

    @SerializedName("cart_source")
    public String H;

    @SerializedName("do_not_override_source")
    public Boolean I;

    @SerializedName("cart_entry")
    public String J;

    @SerializedName("cart_journey_ctx")
    public in.swiggy.android.tejas.oldapi.models.cart.c K;

    @SerializedName("is_incognito_cart")
    public Boolean L;

    @SerializedName("customer_selected_sla_option")
    public String M;

    @SerializedName("cart_saved_preferences")
    public Map<String, String> N;

    @SerializedName("cart_update_coupon_request")
    public List<i> O;

    @SerializedName("freebie_cart_items")
    public List<MenuItemInCart> P;

    @SerializedName("magic_items")
    public List<MenuItemInCart> Q;

    @SerializedName("magic_sub_total")
    public double R;

    @SerializedName("magic_local_total_including_discount")
    public double S;

    @SerializedName("p_segment_id")
    public String T;

    @SerializedName("created_at")
    public long U;

    @SerializedName("cart_continuity_state_attributes")
    public Map<String, String> V;

    @SerializedName("ads_cart_voucher_cross_sell_widget")
    public in.swiggy.android.tejas.oldapi.models.cart.a W;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("sub_total")
    public double f62740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("total_order_count")
    public int f62741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("tax_amount")
    public double f62742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("total_amount")
    public double f62743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("original_amount")
    public double f62744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName(CollectionLinkProcessor.QUERY_PARAM_REST_ID)
    String f62745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("restaurant_name")
    String f62746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SerializedName("restaurant_cover_image")
    public String f62747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SerializedName("restaurant_area")
    String f62748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SerializedName("is_discount")
    public boolean f62749m;

    @SerializedName("local_total_including_discount")
    public double n;

    @SerializedName("delivery_address")
    public Address o;

    @SerializedName("restaurant")
    public m0 p;

    @SerializedName("reviewed_cart_response")
    public e0 s;

    @SerializedName("subscription_plan_id")
    public int t;

    @SerializedName("removed_plan_ids")
    public long u;

    @SerializedName("batch_opt_in")
    public Boolean v;

    @SerializedName("address_nudge_check")
    public Boolean w;

    @SerializedName("tipDetails")
    public in.swiggy.android.tejas.oldapi.models.cart.detip.b x;

    @SerializedName("user_flow_info")
    public f1 y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("cart_container")
    public LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> f62738a = new LinkedHashMap<>();

    @SerializedName("combo_container")
    public LinkedHashMap<String, LinkedHashMap<String, ComboItemInCart>> b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("meal_quantities")
    public LinkedHashMap<String, Integer> f62739c = new LinkedHashMap<>();

    @SerializedName("newRestaurantMetaData")
    public List<m0> q = Collections.EMPTY_LIST;

    @SerializedName("freebie_ids")
    public HashMap<String, String> r = new HashMap<>();

    @SerializedName("mov_savings")
    public double z = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("mov_savings_type")
    public String A = "";

    @SerializedName("selected_sla_option")
    public String D = null;

    public a() {
        Boolean bool = Boolean.FALSE;
        this.G = bool;
        this.I = bool;
        this.L = bool;
        this.M = null;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.U = 0L;
        this.V = null;
        this.W = null;
    }
}
