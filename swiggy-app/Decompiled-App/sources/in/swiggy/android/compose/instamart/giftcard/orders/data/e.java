package in.swiggy.android.compose.instamart.giftcard.orders.data;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.squareup.wire.WireTypeAdapterFactory;
import com.swiggy.im.v1.InfoDetailCard;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gson f33390a;

    public e() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        in.swiggy.android.tejas.network.proto.g.Companion.getClass();
        Gson gsonCreate = gsonBuilder.registerTypeAdapterFactory(new WireTypeAdapterFactory(p0.k(in.swiggy.android.tejas.network.proto.g.typeUrlMap, o0.b(new Pair("type.googleapis.com/swiggy.im.v1.InfoDetailCard", InfoDetailCard.ADAPTER))), false, 2, null)).create();
        gsonCreate.getClass();
        this.f33390a = gsonCreate;
    }
}
