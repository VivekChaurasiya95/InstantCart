package in.swiggy.android.tejas.feature.menu;

import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JB\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0005H§@¢\u0006\u0004\b\n\u0010\u000bJB\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0005H§@¢\u0006\u0004\b\f\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/IMenuItemCollection;", "", "", "collectionId", "restId", "", "lat", "lng", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getItemCollection", "(Ljava/lang/String;Ljava/lang/String;DDLkotlin/coroutines/d;)Ljava/lang/Object;", "getItemCollectionJson", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IMenuItemCollection {
    @k
    @GET("/api/v1/item_collection/{collection_id}")
    Object getItemCollection(@Path("collection_id") String str, @Query(CollectionLinkProcessor.QUERY_PARAM_REST_ID) String str2, @Query("lat") double d2, @Query("lng") double d3, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @GET("/api/v1/item_collection/json/{collection_id}")
    @l
    Object getItemCollectionJson(@Path("collection_id") String str, @Query(CollectionLinkProcessor.QUERY_PARAM_REST_ID) String str2, @Query("lat") double d2, @Query("lng") double d3, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);
}
