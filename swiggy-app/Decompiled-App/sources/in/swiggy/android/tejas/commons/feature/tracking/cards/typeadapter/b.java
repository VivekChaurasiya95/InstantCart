package in.swiggy.android.tejas.commons.feature.tracking.cards.typeadapter;

import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Card;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.DecoratedCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.DoubleExtraLargeCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.ExtraLargeCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.LargeCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaCollectionCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaImageCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaVideoCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.SmallCard;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b extends in.swiggy.android.commons.utils.gson.typeAdaptorFactory.a {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    public static final String DATA = "data";

    @NotNull
    public static final String SUBTYPE = "subtype";

    @NotNull
    public static final String TYPE = "type";

    @NotNull
    private final Class<Card> baseType = Card.class;

    @NotNull
    private final Map<String, Class<? extends Card>> cardTypeMap = p0.g(new Pair("smallCardbasic", SmallCard.class), new Pair("smallCardV2basic", DecoratedCard.class), new Pair("largeCardbasic", LargeCard.class), new Pair("extraLargeCardbasic", ExtraLargeCard.class), new Pair("doubleExtraLargeCardbasic", DoubleExtraLargeCard.class), new Pair("mediaCollectionCardbasic", MediaCollectionCard.class), new Pair("mediaCardimage", MediaImageCard.class), new Pair("mediaCardvideo", MediaVideoCard.class));

    @NotNull
    private final HashMap<String, TypeAdapter<? extends Card>> adapters = new HashMap<>();

    @Override // in.swiggy.android.commons.utils.gson.typeAdaptorFactory.a
    public final TypeAdapter a(in.swiggy.android.commons.utils.gson.a aVar, TypeToken typeToken) {
        Class rawType = typeToken != null ? typeToken.getRawType() : null;
        if (rawType != null && !CardContainer.class.isAssignableFrom(rawType)) {
            return null;
        }
        for (Map.Entry<String, Class<? extends Card>> entry : this.cardTypeMap.entrySet()) {
            this.adapters.put(entry.getKey(), aVar.f31976a.getDelegateAdapter(this, TypeToken.get((Class) entry.getValue())));
        }
        TypeAdapter typeAdapterNullSafe = new in.swiggy.android.tejas.commons.feature.tracking.cards.typeadapter.a(this).nullSafe();
        typeAdapterNullSafe.getClass();
        return typeAdapterNullSafe;
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
