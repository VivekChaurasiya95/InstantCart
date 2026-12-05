package com.swiggy.presentation.food.v2;

import com.appsflyer.attribution.RequestError;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.HelpCard;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.ordercategoryservice.v1.RestaurantCategory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009f\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0003\b\u008e\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u008c\u0002BÒ\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0010\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u0014\u0012\b\b\u0002\u0010$\u001a\u00020\u0014\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u0010\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\b\b\u0002\u0010+\u001a\u00020\u0014\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010.\u001a\u00020\u0014\u0012\b\b\u0002\u0010/\u001a\u00020\u0014\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\b\b\u0002\u00102\u001a\u00020\u0003\u0012\b\b\u0002\u00103\u001a\u00020\u0003\u0012\b\b\u0002\u00104\u001a\u00020\u0014\u0012\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u0002050\u0010\u0012\b\b\u0002\u00107\u001a\u00020\u0003\u0012\b\b\u0002\u00109\u001a\u000208\u0012\b\b\u0002\u0010:\u001a\u00020\u0003\u0012\b\b\u0002\u0010;\u001a\u00020\u0003\u0012\b\b\u0002\u0010<\u001a\u00020\u0014\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=\u0012\u000e\b\u0002\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u0010\u0012\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u0010\u0012\u000e\b\u0002\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u0010\u0012\b\b\u0002\u0010E\u001a\u00020\u0003\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010F\u0012\b\b\u0002\u0010I\u001a\u00020H\u0012\b\b\u0002\u0010J\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\u0010\u0012\b\b\u0002\u0010M\u001a\u00020\u0014\u0012\b\b\u0002\u0010O\u001a\u00020N\u0012\b\b\u0002\u0010P\u001a\u00020\u0003\u0012\b\b\u0002\u0010Q\u001a\u00020\u0014\u0012\b\b\u0002\u0010R\u001a\u00020\u0014\u0012\b\b\u0002\u0010S\u001a\u00020\u0014\u0012\b\b\u0002\u0010T\u001a\u00020\u0003\u0012\n\b\u0002\u0010V\u001a\u0004\u0018\u00010U\u0012\n\b\u0002\u0010X\u001a\u0004\u0018\u00010W\u0012\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010Y\u0012\n\b\u0002\u0010[\u001a\u0004\u0018\u00010W\u0012\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\\\u0012\n\b\u0002\u0010_\u001a\u0004\u0018\u00010^\u0012\b\b\u0002\u0010a\u001a\u00020`\u0012\u000e\b\u0002\u0010c\u001a\b\u0012\u0004\u0012\u00020b0\u0010\u0012\n\b\u0002\u0010e\u001a\u0004\u0018\u00010d\u0012\b\b\u0002\u0010f\u001a\u00020\u0014\u0012\u000e\b\u0002\u0010h\u001a\b\u0012\u0004\u0012\u00020g0\u0010\u0012\b\b\u0002\u0010i\u001a\u00020\u0003\u0012\b\b\u0002\u0010j\u001a\u00020\u0003\u0012\b\b\u0002\u0010k\u001a\u00020\u0003\u0012\n\b\u0002\u0010m\u001a\u0004\u0018\u00010l\u0012\n\b\u0002\u0010o\u001a\u0004\u0018\u00010n\u0012\b\b\u0002\u0010p\u001a\u00020\u0014\u0012\b\b\u0002\u0010q\u001a\u00020\u0014\u0012\n\b\u0002\u0010s\u001a\u0004\u0018\u00010r\u0012\b\b\u0002\u0010u\u001a\u00020t\u0012\n\b\u0002\u0010w\u001a\u0004\u0018\u00010v\u0012\b\b\u0002\u0010y\u001a\u00020x\u0012\n\b\u0002\u0010{\u001a\u0004\u0018\u00010z\u0012\b\b\u0002\u0010|\u001a\u00020\u0003\u0012\b\b\u0002\u0010}\u001a\u00020\u0014\u0012\b\b\u0002\u0010~\u001a\u00020\u0014\u0012\t\b\u0002\u0010\u0080\u0001\u001a\u00020\u007f¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001d\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0004\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001d\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0005\u0010\u0083\u0001\u001a\u0006\b\u0086\u0001\u0010\u0085\u0001R\u001d\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0006\u0010\u0083\u0001\u001a\u0006\b\u0087\u0001\u0010\u0085\u0001R\u001f\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\b\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001d\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\t\u0010\u0083\u0001\u001a\u0006\b\u008b\u0001\u0010\u0085\u0001R\u001d\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\n\u0010\u0083\u0001\u001a\u0006\b\u008c\u0001\u0010\u0085\u0001R\u001d\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u000b\u0010\u0083\u0001\u001a\u0006\b\u008d\u0001\u0010\u0085\u0001R\u001d\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\f\u0010\u0083\u0001\u001a\u0006\b\u008e\u0001\u0010\u0085\u0001R\u001d\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\r\u0010\u0083\u0001\u001a\u0006\b\u008f\u0001\u0010\u0085\u0001R\u001d\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u000e\u0010\u0083\u0001\u001a\u0006\b\u0090\u0001\u0010\u0085\u0001R\u001d\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u000f\u0010\u0083\u0001\u001a\u0006\b\u0091\u0001\u0010\u0085\u0001R\u001d\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0013\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001d\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0015\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001d\u0010\u0016\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0016\u0010\u0095\u0001\u001a\u0006\b\u0098\u0001\u0010\u0097\u0001R\u001d\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0018\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001d\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0019\u0010\u0083\u0001\u001a\u0006\b\u009c\u0001\u0010\u0085\u0001R\u001d\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001a\u0010\u0083\u0001\u001a\u0006\b\u009d\u0001\u0010\u0085\u0001R\u001d\u0010\u001b\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001b\u0010\u0095\u0001\u001a\u0006\b\u009e\u0001\u0010\u0097\u0001R\u001d\u0010\u001c\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001c\u0010\u0095\u0001\u001a\u0006\b\u009f\u0001\u0010\u0097\u0001R\u001d\u0010\u001d\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001d\u0010\u0095\u0001\u001a\u0006\b \u0001\u0010\u0097\u0001R\u001f\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001f\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u001d\u0010\"\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\"\u0010\u0083\u0001\u001a\u0006\b¤\u0001\u0010\u0085\u0001R\u001d\u0010#\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b#\u0010\u0095\u0001\u001a\u0006\b¥\u0001\u0010\u0097\u0001R\u001d\u0010$\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b$\u0010\u0095\u0001\u001a\u0006\b¦\u0001\u0010\u0097\u0001R\u001d\u0010%\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b%\u0010\u0083\u0001\u001a\u0006\b§\u0001\u0010\u0085\u0001R\u001d\u0010&\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b&\u0010\u0083\u0001\u001a\u0006\b¨\u0001\u0010\u0085\u0001R\u001f\u0010*\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b*\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R\u001c\u0010+\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b+\u0010\u0095\u0001\u001a\u0005\b+\u0010\u0097\u0001R\u001f\u0010-\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b-\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u001c\u0010.\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b.\u0010\u0095\u0001\u001a\u0005\b.\u0010\u0097\u0001R\u001c\u0010/\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b/\u0010\u0095\u0001\u001a\u0005\b/\u0010\u0097\u0001R\u001f\u00101\u001a\u0004\u0018\u0001008\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b1\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u001d\u00102\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b2\u0010\u0083\u0001\u001a\u0006\b²\u0001\u0010\u0085\u0001R\u001d\u00103\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b3\u0010\u0083\u0001\u001a\u0006\b³\u0001\u0010\u0085\u0001R\u001c\u00104\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b4\u0010\u0095\u0001\u001a\u0005\b4\u0010\u0097\u0001R\u001d\u00107\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b7\u0010\u0083\u0001\u001a\u0006\b´\u0001\u0010\u0085\u0001R\u001d\u00109\u001a\u0002088\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b9\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R\u001d\u0010:\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b:\u0010\u0083\u0001\u001a\u0006\b¸\u0001\u0010\u0085\u0001R\u001d\u0010;\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b;\u0010\u0083\u0001\u001a\u0006\b¹\u0001\u0010\u0085\u0001R\u001c\u0010<\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b<\u0010\u0095\u0001\u001a\u0005\b<\u0010\u0097\u0001R\u001f\u0010>\u001a\u0004\u0018\u00010=8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b>\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R\u001d\u0010E\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bE\u0010\u0083\u0001\u001a\u0006\b½\u0001\u0010\u0085\u0001R\u001f\u0010G\u001a\u0004\u0018\u00010F8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bG\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001R\u001d\u0010I\u001a\u00020H8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bI\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u001d\u0010J\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bJ\u0010\u0083\u0001\u001a\u0006\bÄ\u0001\u0010\u0085\u0001R\u001d\u0010M\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bM\u0010\u0095\u0001\u001a\u0006\bÅ\u0001\u0010\u0097\u0001R\u001d\u0010O\u001a\u00020N8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bO\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R\u001d\u0010P\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bP\u0010\u0083\u0001\u001a\u0006\bÉ\u0001\u0010\u0085\u0001R\u001d\u0010Q\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bQ\u0010\u0095\u0001\u001a\u0006\bÊ\u0001\u0010\u0097\u0001R\u001d\u0010R\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bR\u0010\u0095\u0001\u001a\u0006\bË\u0001\u0010\u0097\u0001R\u001c\u0010S\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bS\u0010\u0095\u0001\u001a\u0005\bS\u0010\u0097\u0001R\u001d\u0010T\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bT\u0010\u0083\u0001\u001a\u0006\bÌ\u0001\u0010\u0085\u0001R\u001f\u0010V\u001a\u0004\u0018\u00010U8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bV\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u001f\u0010X\u001a\u0004\u0018\u00010W8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bX\u0010Ð\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001R\u001f\u0010Z\u001a\u0004\u0018\u00010Y8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bZ\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001R\u001f\u0010[\u001a\u0004\u0018\u00010W8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b[\u0010Ð\u0001\u001a\u0006\bÖ\u0001\u0010Ò\u0001R\u001f\u0010]\u001a\u0004\u0018\u00010\\8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b]\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001R\u001f\u0010_\u001a\u0004\u0018\u00010^8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b_\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001R\u001d\u0010a\u001a\u00020`8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\ba\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001R\u001f\u0010e\u001a\u0004\u0018\u00010d8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\be\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001R\u001c\u0010f\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bf\u0010\u0095\u0001\u001a\u0005\bf\u0010\u0097\u0001R\u001d\u0010i\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bi\u0010\u0083\u0001\u001a\u0006\bã\u0001\u0010\u0085\u0001R\u001d\u0010j\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bj\u0010\u0083\u0001\u001a\u0006\bä\u0001\u0010\u0085\u0001R\u001d\u0010k\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bk\u0010\u0083\u0001\u001a\u0006\bå\u0001\u0010\u0085\u0001R\u001f\u0010m\u001a\u0004\u0018\u00010l8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bm\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001R\u001f\u0010o\u001a\u0004\u0018\u00010n8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bo\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001R\u001d\u0010p\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bp\u0010\u0095\u0001\u001a\u0006\bì\u0001\u0010\u0097\u0001R\u001d\u0010q\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bq\u0010\u0095\u0001\u001a\u0006\bí\u0001\u0010\u0097\u0001R\u001f\u0010s\u001a\u0004\u0018\u00010r8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bs\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001R\u001d\u0010u\u001a\u00020t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bu\u0010ñ\u0001\u001a\u0006\bò\u0001\u0010ó\u0001R\u001f\u0010w\u001a\u0004\u0018\u00010v8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bw\u0010ô\u0001\u001a\u0006\bõ\u0001\u0010ö\u0001R\u001d\u0010y\u001a\u00020x8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\by\u0010÷\u0001\u001a\u0006\bø\u0001\u0010ù\u0001R\u001f\u0010{\u001a\u0004\u0018\u00010z8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b{\u0010ú\u0001\u001a\u0006\bû\u0001\u0010ü\u0001R\u001d\u0010|\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b|\u0010\u0083\u0001\u001a\u0006\bý\u0001\u0010\u0085\u0001R\u001d\u0010}\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b}\u0010\u0095\u0001\u001a\u0006\bþ\u0001\u0010\u0097\u0001R\u001d\u0010~\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b~\u0010\u0095\u0001\u001a\u0006\bÿ\u0001\u0010\u0097\u0001R#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0011\u0010\u0080\u0002\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002R#\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b!\u0010\u0080\u0002\u001a\u0006\b\u0083\u0002\u0010\u0082\u0002R#\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b(\u0010\u0080\u0002\u001a\u0006\b\u0084\u0002\u0010\u0082\u0002R#\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b6\u0010\u0080\u0002\u001a\u0006\b\u0085\u0002\u0010\u0082\u0002R#\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b@\u0010\u0080\u0002\u001a\u0006\b\u0086\u0002\u0010\u0082\u0002R#\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bB\u0010\u0080\u0002\u001a\u0006\b\u0087\u0002\u0010\u0082\u0002R#\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bD\u0010\u0080\u0002\u001a\u0006\b\u0088\u0002\u0010\u0082\u0002R#\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bL\u0010\u0080\u0002\u001a\u0006\b\u0089\u0002\u0010\u0082\u0002R#\u0010c\u001a\b\u0012\u0004\u0012\u00020b0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bc\u0010\u0080\u0002\u001a\u0006\b\u008a\u0002\u0010\u0082\u0002R#\u0010h\u001a\b\u0012\u0004\u0012\u00020g0\u00108\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bh\u0010\u0080\u0002\u001a\u0006\b\u008b\u0002\u0010\u0082\u0002¨\u0006\u008d\u0002"}, d2 = {"Lcom/swiggy/presentation/food/v2/StaticRestaurantInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "name", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "Lcom/swiggy/presentation/food/v2/RestaurantSlugs;", "slugs", "unique_id", "cloudinary_image_id", "address", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY, "area_name", "cost_for_two", "cost_for_two_message", "", "cuisines", "", "avg_rating", "", "veg", "favourite", "", "parent_id", "avg_rating_string", "total_ratings_string", "promoted", "select", "sld", "Lcom/swiggy/presentation/food/v2/ToolTip;", "tool_tip", "Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "ribbon", "slug_string", "multi_outlet", "third_party_address", "third_party_vendor", "new_user_default_string", "Lcom/swiggy/presentation/food/v2/RatingDisposition;", "rating_disposition_list", "Lcom/swiggy/presentation/food/v2/UserLastRatingDetails;", "user_last_rating_details", "is_preorderable", "Lcom/swiggy/presentation/food/v2/PreOrderSlot;", "pre_order_slot", "is_festive_preorder", "is_cafe", "Lcom/swiggy/presentation/food/v2/RestaurantTakeawayInfo;", "takeaway_info", "unorderable_message", "full_address", "is_open", "Lcom/swiggy/presentation/food/v2/RestaurantLabel;", "labels", "logo", "", "total_ratings", "type", "similar_restaurant_available", "is_slot_invalid", "Lcom/swiggy/presentation/food/v2/HeaderBanner;", "header_banner", "Lcom/swiggy/presentation/food/v2/ExpectationNotifier;", "expectation_notifiers", "Lcom/swiggy/presentation/food/v2/TradeCampaignHeader;", "trade_campaign_headers_v2", "Lcom/swiggy/presentation/food/v2/GeneralPurposeOuterInfo;", "general_purpose_info_list_v2", "alt_text", "Lcom/swiggy/presentation/food/v2/StaticRestaurantInfo$Accessibility;", "accessibility", "Lcom/swiggy/presentation/food/v2/RatingSlab;", "rating_slab", "availability_serviceability_message", "Lcom/swiggy/presentation/food/v2/RestAttributes;", Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, "has_healthy_items", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "restaurant_category", "background_image", "has_bestseller_items", "has_guiltfree_items", "is_guiltfree_brand", "brand_header_text", "Lcom/swiggy/presentation/food/v2/NearestOutletNudge;", "nearest_outlet_nudge", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/presentation/food/v2/DisabledInfo;", "disabled_info", "read_reviews_cta", "Lcom/swiggy/presentation/food/v2/AdsUI;", "differentiated_ui", "Lcom/swiggy/presentation/food/v2/ReviewsSummary;", "reviews_summary", "Lcom/swiggy/presentation/food/v2/RestaurantDisplayType;", "display_type", "Lcom/swiggy/presentation/food/v2/MediaDetails;", "media_details", "Lcom/swiggy/presentation/food/v2/ShowAllOutlet;", "show_all_outlet", "is_newly_onboarded", "Lcom/swiggy/presentation/food/v2/CreatorContent;", "creator_contents", "area_postal_code", "lat_long", "restaurant_description", "Lcom/swiggy/gandalf/widgets/v2/HelpCard;", "help_card", "Lcom/swiggy/presentation/food/v2/CategoryOrderValueConstraints;", "constraints", "enable_menuv2_bulk_edit_quantity", "has_kidscategory_items", "Lcom/swiggy/presentation/food/v2/ExternalRatings;", "external_ratings", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "ratings_display_preference", "Lcom/swiggy/presentation/food/v2/BackgroundImageOverlayInfo;", "background_image_overlay_info", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "menu_page_display_type", "Lcom/swiggy/presentation/food/v2/FeaturedSectionInfo;", "featured_section_info", FirebaseAnalytics.Param.CAMPAIGN_ID, "disable_search", "has_bolt_items", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/RestaurantSlugs;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;DZZJLjava/lang/String;Ljava/lang/String;ZZZLcom/swiggy/presentation/food/v2/ToolTip;Ljava/util/List;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/presentation/food/v2/UserLastRatingDetails;ZLcom/swiggy/presentation/food/v2/PreOrderSlot;ZZLcom/swiggy/presentation/food/v2/RestaurantTakeawayInfo;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLcom/swiggy/presentation/food/v2/HeaderBanner;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/StaticRestaurantInfo$Accessibility;Lcom/swiggy/presentation/food/v2/RatingSlab;Ljava/lang/String;Ljava/util/List;ZLcom/swiggy/ordercategoryservice/v1/RestaurantCategory;Ljava/lang/String;ZZZLjava/lang/String;Lcom/swiggy/presentation/food/v2/NearestOutletNudge;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/presentation/food/v2/DisabledInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/presentation/food/v2/AdsUI;Lcom/swiggy/presentation/food/v2/ReviewsSummary;Lcom/swiggy/presentation/food/v2/RestaurantDisplayType;Ljava/util/List;Lcom/swiggy/presentation/food/v2/ShowAllOutlet;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/HelpCard;Lcom/swiggy/presentation/food/v2/CategoryOrderValueConstraints;ZZLcom/swiggy/presentation/food/v2/ExternalRatings;Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;Lcom/swiggy/presentation/food/v2/BackgroundImageOverlayInfo;Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;Lcom/swiggy/presentation/food/v2/FeaturedSectionInfo;Ljava/lang/String;ZZLokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "getCity", "Lcom/swiggy/presentation/food/v2/RestaurantSlugs;", "getSlugs", "()Lcom/swiggy/presentation/food/v2/RestaurantSlugs;", "getUnique_id", "getCloudinary_image_id", "getAddress", "getLocality", "getArea_name", "getCost_for_two", "getCost_for_two_message", "D", "getAvg_rating", "()D", "Z", "getVeg", "()Z", "getFavourite", "J", "getParent_id", "()J", "getAvg_rating_string", "getTotal_ratings_string", "getPromoted", "getSelect", "getSld", "Lcom/swiggy/presentation/food/v2/ToolTip;", "getTool_tip", "()Lcom/swiggy/presentation/food/v2/ToolTip;", "getSlug_string", "getMulti_outlet", "getThird_party_address", "getThird_party_vendor", "getNew_user_default_string", "Lcom/swiggy/presentation/food/v2/UserLastRatingDetails;", "getUser_last_rating_details", "()Lcom/swiggy/presentation/food/v2/UserLastRatingDetails;", "Lcom/swiggy/presentation/food/v2/PreOrderSlot;", "getPre_order_slot", "()Lcom/swiggy/presentation/food/v2/PreOrderSlot;", "Lcom/swiggy/presentation/food/v2/RestaurantTakeawayInfo;", "getTakeaway_info", "()Lcom/swiggy/presentation/food/v2/RestaurantTakeawayInfo;", "getUnorderable_message", "getFull_address", "getLogo", "I", "getTotal_ratings", "()I", "getType", "getSimilar_restaurant_available", "Lcom/swiggy/presentation/food/v2/HeaderBanner;", "getHeader_banner", "()Lcom/swiggy/presentation/food/v2/HeaderBanner;", "getAlt_text", "Lcom/swiggy/presentation/food/v2/StaticRestaurantInfo$Accessibility;", "getAccessibility", "()Lcom/swiggy/presentation/food/v2/StaticRestaurantInfo$Accessibility;", "Lcom/swiggy/presentation/food/v2/RatingSlab;", "getRating_slab", "()Lcom/swiggy/presentation/food/v2/RatingSlab;", "getAvailability_serviceability_message", "getHas_healthy_items", "Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "getRestaurant_category", "()Lcom/swiggy/ordercategoryservice/v1/RestaurantCategory;", "getBackground_image", "getHas_bestseller_items", "getHas_guiltfree_items", "getBrand_header_text", "Lcom/swiggy/presentation/food/v2/NearestOutletNudge;", "getNearest_outlet_nudge", "()Lcom/swiggy/presentation/food/v2/NearestOutletNudge;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/presentation/food/v2/DisabledInfo;", "getDisabled_info", "()Lcom/swiggy/presentation/food/v2/DisabledInfo;", "getRead_reviews_cta", "Lcom/swiggy/presentation/food/v2/AdsUI;", "getDifferentiated_ui", "()Lcom/swiggy/presentation/food/v2/AdsUI;", "Lcom/swiggy/presentation/food/v2/ReviewsSummary;", "getReviews_summary", "()Lcom/swiggy/presentation/food/v2/ReviewsSummary;", "Lcom/swiggy/presentation/food/v2/RestaurantDisplayType;", "getDisplay_type", "()Lcom/swiggy/presentation/food/v2/RestaurantDisplayType;", "Lcom/swiggy/presentation/food/v2/ShowAllOutlet;", "getShow_all_outlet", "()Lcom/swiggy/presentation/food/v2/ShowAllOutlet;", "getArea_postal_code", "getLat_long", "getRestaurant_description", "Lcom/swiggy/gandalf/widgets/v2/HelpCard;", "getHelp_card", "()Lcom/swiggy/gandalf/widgets/v2/HelpCard;", "Lcom/swiggy/presentation/food/v2/CategoryOrderValueConstraints;", "getConstraints", "()Lcom/swiggy/presentation/food/v2/CategoryOrderValueConstraints;", "getEnable_menuv2_bulk_edit_quantity", "getHas_kidscategory_items", "Lcom/swiggy/presentation/food/v2/ExternalRatings;", "getExternal_ratings", "()Lcom/swiggy/presentation/food/v2/ExternalRatings;", "Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "getRatings_display_preference", "()Lcom/swiggy/presentation/food/v2/RatingsDisplayPreference;", "Lcom/swiggy/presentation/food/v2/BackgroundImageOverlayInfo;", "getBackground_image_overlay_info", "()Lcom/swiggy/presentation/food/v2/BackgroundImageOverlayInfo;", "Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "getMenu_page_display_type", "()Lcom/swiggy/presentation/food/v2/MenuPageDisplayType;", "Lcom/swiggy/presentation/food/v2/FeaturedSectionInfo;", "getFeatured_section_info", "()Lcom/swiggy/presentation/food/v2/FeaturedSectionInfo;", "getCampaign_id", "getDisable_search", "getHas_bolt_items", "Ljava/util/List;", "getCuisines", "()Ljava/util/List;", "getRibbon", "getRating_disposition_list", "getLabels", "getExpectation_notifiers", "getTrade_campaign_headers_v2", "getGeneral_purpose_info_list_v2", "getAttributes", "getMedia_details", "getCreator_contents", "Accessibility", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StaticRestaurantInfo extends Message {

    @NotNull
    public static final ProtoAdapter<StaticRestaurantInfo> ADAPTER = new sc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StaticRestaurantInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.StaticRestaurantInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StaticRestaurantInfo$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 49, tag = 56)
    private final Accessibility accessibility;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = SkeinParameters.PARAM_TYPE_MESSAGE, tag = 55)
    @NotNull
    private final String alt_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "areaName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String area_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "areaPostalCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 71, tag = 78)
    @NotNull
    private final String area_postal_code;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestAttributes#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 52, tag = 59)
    @NotNull
    private final List<RestAttributes> attributes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "availabilityServiceabilityMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 51, tag = 58)
    @NotNull
    private final String availability_serviceability_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "avgRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final double avg_rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "avgRatingString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 18)
    @NotNull
    private final String avg_rating_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 55, tag = 62)
    @NotNull
    private final String background_image;

    @WireField(adapter = "com.swiggy.presentation.food.v2.BackgroundImageOverlayInfo#ADAPTER", jsonName = "backgroundImageOverlayInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION, tag = 87)
    private final BackgroundImageOverlayInfo background_image_overlay_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "brandHeaderText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 59, tag = 66)
    @NotNull
    private final String brand_header_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "campaignId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 83, tag = 90)
    @NotNull
    private final String campaign_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "cloudinaryImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String cloudinary_image_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CategoryOrderValueConstraints#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 75, tag = 82)
    private final CategoryOrderValueConstraints constraints;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "costForTwo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String cost_for_two;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "costForTwoMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String cost_for_two_message;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CreatorContent#ADAPTER", jsonName = "creatorContents", label = WireField.Label.REPEATED, schemaIndex = JPAKEParticipant.STATE_ROUND_3_VALIDATED, tag = 77)
    @NotNull
    private final List<CreatorContent> creator_contents;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 61, tag = 68)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 11, tag = 12)
    @NotNull
    private final List<String> cuisines;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AdsUI#ADAPTER", jsonName = "differentiatedUi", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 64, tag = 71)
    private final AdsUI differentiated_ui;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "disableSearch", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 84, tag = 91)
    private final boolean disable_search;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DisabledInfo#ADAPTER", jsonName = "disabledInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 62, tag = 69)
    private final DisabledInfo disabled_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantDisplayType#ADAPTER", jsonName = "displayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 66, tag = 73)
    @NotNull
    private final RestaurantDisplayType display_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "enableMenuv2BulkEditQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 76, tag = 83)
    private final boolean enable_menuv2_bulk_edit_quantity;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ExpectationNotifier#ADAPTER", jsonName = "expectationNotifiers", label = WireField.Label.REPEATED, schemaIndex = 45, tag = 52)
    @NotNull
    private final List<ExpectationNotifier> expectation_notifiers;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ExternalRatings#ADAPTER", jsonName = "externalRatings", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 78, tag = 85)
    private final ExternalRatings external_ratings;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final boolean favourite;

    @WireField(adapter = "com.swiggy.presentation.food.v2.FeaturedSectionInfo#ADAPTER", jsonName = "featuredSectionInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 82, tag = 89)
    private final FeaturedSectionInfo featured_section_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fullAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 36, tag = 43)
    @NotNull
    private final String full_address;

    @WireField(adapter = "com.swiggy.presentation.food.v2.GeneralPurposeOuterInfo#ADAPTER", jsonName = "generalPurposeInfoListV2", label = WireField.Label.REPEATED, schemaIndex = 47, tag = 54)
    @NotNull
    private final List<GeneralPurposeOuterInfo> general_purpose_info_list_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasBestsellerItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 56, tag = SkeinParameters.PARAM_TYPE_OUTPUT)
    private final boolean has_bestseller_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasBoltItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 85, tag = 92)
    private final boolean has_bolt_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasGuiltfreeItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 57, tag = 64)
    private final boolean has_guiltfree_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasHealthyItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 53, tag = JPAKEParticipant.STATE_ROUND_3_CREATED)
    private final boolean has_healthy_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasKidscategoryItems", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 77, tag = 84)
    private final boolean has_kidscategory_items;

    @WireField(adapter = "com.swiggy.presentation.food.v2.HeaderBanner#ADAPTER", jsonName = "headerBanner", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 44, tag = 51)
    private final HeaderBanner header_banner;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HelpCard#ADAPTER", jsonName = "helpCard", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 74, tag = 81)
    private final HelpCard help_card;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isCafe", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 33, tag = 40)
    private final boolean is_cafe;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFestivePreorder", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 32, tag = 39)
    private final boolean is_festive_preorder;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isGuiltfreeBrand", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 58, tag = 65)
    private final boolean is_guiltfree_brand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isNewlyOnboarded", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 69, tag = 76)
    private final boolean is_newly_onboarded;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOpen", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 37, tag = 44)
    private final boolean is_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isPreorderable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 30, tag = 37)
    private final boolean is_preorderable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSlotInvalid", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 43, tag = 50)
    private final boolean is_slot_invalid;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantLabel#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 38, tag = 45)
    @NotNull
    private final List<RestaurantLabel> labels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "latLong", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 72, tag = 79)
    @NotNull
    private final String lat_long;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String locality;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 39, tag = 46)
    @NotNull
    private final String logo;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MediaDetails#ADAPTER", jsonName = "mediaDetails", label = WireField.Label.REPEATED, schemaIndex = 67, tag = 74)
    @NotNull
    private final List<MediaDetails> media_details;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MenuPageDisplayType#ADAPTER", jsonName = "menuPageDisplayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 81, tag = 88)
    @NotNull
    private final MenuPageDisplayType menu_page_display_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "multiOutlet", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 31)
    private final boolean multi_outlet;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.presentation.food.v2.NearestOutletNudge#ADAPTER", jsonName = "nearestOutletNudge", label = WireField.Label.OMIT_IDENTITY, schemaIndex = JPAKEParticipant.STATE_ROUND_3_CREATED, tag = 67)
    private final NearestOutletNudge nearest_outlet_nudge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "newUserDefaultString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 34)
    @NotNull
    private final String new_user_default_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "parentId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 17)
    private final long parent_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PreOrderSlot#ADAPTER", jsonName = "preOrderSlot", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 31, tag = 38)
    private final PreOrderSlot pre_order_slot;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = 20)
    private final boolean promoted;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RatingDisposition#ADAPTER", jsonName = "ratingDispositionList", label = WireField.Label.REPEATED, schemaIndex = 28, tag = InputImage.IMAGE_FORMAT_YUV_420_888)
    @NotNull
    private final List<RatingDisposition> rating_disposition_list;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RatingSlab#ADAPTER", jsonName = "ratingSlab", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 50, tag = 57)
    @NotNull
    private final RatingSlab rating_slab;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RatingsDisplayPreference#ADAPTER", jsonName = "ratingsDisplayPreference", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 79, tag = 86)
    @NotNull
    private final RatingsDisplayPreference ratings_display_preference;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "readReviewsCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = SkeinParameters.PARAM_TYPE_OUTPUT, tag = JPAKEParticipant.STATE_ROUND_3_VALIDATED)
    private final Cta read_reviews_cta;

    @WireField(adapter = "com.swiggy.ordercategoryservice.v1.RestaurantCategory#ADAPTER", jsonName = "restaurantCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 54, tag = 61)
    @NotNull
    private final RestaurantCategory restaurant_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "restaurantDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 73, tag = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION)
    @NotNull
    private final String restaurant_description;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ReviewsSummary#ADAPTER", jsonName = "reviewsSummary", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 65, tag = 72)
    private final ReviewsSummary reviews_summary;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Ribbon#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 22, tag = 29)
    @NotNull
    private final List<Ribbon> ribbon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 26)
    private final boolean select;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ShowAllOutlet#ADAPTER", jsonName = "showAllOutlet", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 68, tag = 75)
    private final ShowAllOutlet show_all_outlet;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "similarRestaurantAvailable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 42, tag = 49)
    @NotNull
    private final String similar_restaurant_available;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    private final boolean sld;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "slugString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 30)
    @NotNull
    private final String slug_string;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantSlugs#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final RestaurantSlugs slugs;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantTakeawayInfo#ADAPTER", jsonName = "takeawayInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 34, tag = RequestError.NO_DEV_KEY)
    private final RestaurantTakeawayInfo takeaway_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "thirdPartyAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 32)
    private final boolean third_party_address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "thirdPartyVendor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = 33)
    @NotNull
    private final String third_party_vendor;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ToolTip#ADAPTER", jsonName = "toolTip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 28)
    private final ToolTip tool_tip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "totalRatings", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 40, tag = 47)
    private final int total_ratings;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "totalRatingsString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final String total_ratings_string;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TradeCampaignHeader#ADAPTER", jsonName = "tradeCampaignHeadersV2", label = WireField.Label.REPEATED, schemaIndex = 46, tag = 53)
    @NotNull
    private final List<TradeCampaignHeader> trade_campaign_headers_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = RequestError.NO_DEV_KEY, tag = SkeinParameters.PARAM_TYPE_MESSAGE)
    @NotNull
    private final String type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "uniqueId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String unique_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unorderableMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = InputImage.IMAGE_FORMAT_YUV_420_888, tag = 42)
    @NotNull
    private final String unorderable_message;

    @WireField(adapter = "com.swiggy.presentation.food.v2.UserLastRatingDetails#ADAPTER", jsonName = "userLastRatingDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 36)
    private final UserLastRatingDetails user_last_rating_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean veg;

    /* JADX WARN: Illegal instructions before constructor call */
    public StaticRestaurantInfo(String str, String str2, String str3, RestaurantSlugs restaurantSlugs, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, double d2, boolean z, boolean z2, long j2, String str11, String str12, boolean z3, boolean z4, boolean z5, ToolTip toolTip, List list2, String str13, boolean z6, boolean z7, String str14, String str15, List list3, UserLastRatingDetails userLastRatingDetails, boolean z8, PreOrderSlot preOrderSlot, boolean z9, boolean z10, RestaurantTakeawayInfo restaurantTakeawayInfo, String str16, String str17, boolean z11, List list4, String str18, int i2, String str19, String str20, boolean z12, HeaderBanner headerBanner, List list5, List list6, List list7, String str21, Accessibility accessibility, RatingSlab ratingSlab, String str22, List list8, boolean z13, RestaurantCategory restaurantCategory, String str23, boolean z14, boolean z15, boolean z16, String str24, NearestOutletNudge nearestOutletNudge, Cta cta, DisabledInfo disabledInfo, Cta cta2, AdsUI adsUI, ReviewsSummary reviewsSummary, RestaurantDisplayType restaurantDisplayType, List list9, ShowAllOutlet showAllOutlet, boolean z17, List list10, String str25, String str26, String str27, HelpCard helpCard, CategoryOrderValueConstraints categoryOrderValueConstraints, boolean z18, boolean z19, ExternalRatings externalRatings, RatingsDisplayPreference ratingsDisplayPreference, BackgroundImageOverlayInfo backgroundImageOverlayInfo, MenuPageDisplayType menuPageDisplayType, FeaturedSectionInfo featuredSectionInfo, String str28, boolean z20, boolean z21, ByteString byteString, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        String str29 = (i3 & 1) != 0 ? "" : str;
        String str30 = (i3 & 2) != 0 ? "" : str2;
        String str31 = (i3 & 4) != 0 ? "" : str3;
        RestaurantSlugs restaurantSlugs2 = (i3 & 8) != 0 ? null : restaurantSlugs;
        String str32 = (i3 & 16) != 0 ? "" : str4;
        String str33 = (i3 & 32) != 0 ? "" : str5;
        String str34 = (i3 & 64) != 0 ? "" : str6;
        String str35 = (i3 & 128) != 0 ? "" : str7;
        String str36 = (i3 & 256) != 0 ? "" : str8;
        String str37 = (i3 & 512) != 0 ? "" : str9;
        String str38 = (i3 & 1024) != 0 ? "" : str10;
        List list11 = (i3 & Barcode.FORMAT_PDF417) != 0 ? EmptyList.f87280a : list;
        String str39 = str29;
        double d3 = (i3 & 4096) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2;
        boolean z22 = (i3 & 8192) != 0 ? false : z;
        boolean z23 = (i3 & 16384) != 0 ? false : z2;
        long j3 = (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? 0L : j2;
        String str40 = (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str11;
        String str41 = (i3 & 131072) != 0 ? "" : str12;
        boolean z24 = (i3 & 262144) != 0 ? false : z3;
        boolean z25 = (i3 & 524288) != 0 ? false : z4;
        boolean z26 = (i3 & 1048576) != 0 ? false : z5;
        ToolTip toolTip2 = (i3 & 2097152) != 0 ? null : toolTip;
        List list12 = (i3 & 4194304) != 0 ? EmptyList.f87280a : list2;
        String str42 = (i3 & 8388608) != 0 ? "" : str13;
        boolean z27 = (i3 & 16777216) != 0 ? false : z6;
        boolean z28 = (i3 & 33554432) != 0 ? false : z7;
        String str43 = (i3 & 67108864) != 0 ? "" : str14;
        String str44 = (i3 & 134217728) != 0 ? "" : str15;
        List list13 = (i3 & 268435456) != 0 ? EmptyList.f87280a : list3;
        UserLastRatingDetails userLastRatingDetails2 = (i3 & 536870912) != 0 ? null : userLastRatingDetails;
        boolean z29 = (i3 & 1073741824) != 0 ? false : z8;
        PreOrderSlot preOrderSlot2 = (i3 & Integer.MIN_VALUE) != 0 ? null : preOrderSlot;
        this(str39, str30, str31, restaurantSlugs2, str32, str33, str34, str35, str36, str37, str38, list11, d3, z22, z23, j3, str40, str41, z24, z25, z26, toolTip2, list12, str42, z27, z28, str43, str44, list13, userLastRatingDetails2, z29, preOrderSlot2, (i4 & 1) != 0 ? false : z9, (i4 & 2) != 0 ? false : z10, (i4 & 4) != 0 ? null : restaurantTakeawayInfo, (i4 & 8) != 0 ? "" : str16, (i4 & 16) != 0 ? "" : str17, (i4 & 32) != 0 ? false : z11, (i4 & 64) != 0 ? EmptyList.f87280a : list4, (i4 & 128) != 0 ? "" : str18, (i4 & 256) != 0 ? 0 : i2, (i4 & 512) != 0 ? "" : str19, (i4 & 1024) != 0 ? "" : str20, (i4 & Barcode.FORMAT_PDF417) != 0 ? false : z12, (i4 & 4096) != 0 ? null : headerBanner, (i4 & 8192) != 0 ? EmptyList.f87280a : list5, (i4 & 16384) != 0 ? EmptyList.f87280a : list6, (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? EmptyList.f87280a : list7, (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str21, (i4 & 131072) != 0 ? null : accessibility, (i4 & 262144) != 0 ? RatingSlab.RATING_SLAB_INVALID.INSTANCE : ratingSlab, (i4 & 524288) != 0 ? "" : str22, (i4 & 1048576) != 0 ? EmptyList.f87280a : list8, (i4 & 2097152) != 0 ? false : z13, (i4 & 4194304) != 0 ? RestaurantCategory.RESTAURANT_CATEGORY_INVALID.INSTANCE : restaurantCategory, (i4 & 8388608) != 0 ? "" : str23, (i4 & 16777216) != 0 ? false : z14, (i4 & 33554432) != 0 ? false : z15, (i4 & 67108864) != 0 ? false : z16, (i4 & 134217728) != 0 ? "" : str24, (i4 & 268435456) != 0 ? null : nearestOutletNudge, (i4 & 536870912) != 0 ? null : cta, (i4 & 1073741824) != 0 ? null : disabledInfo, (i4 & Integer.MIN_VALUE) != 0 ? null : cta2, (i5 & 1) != 0 ? null : adsUI, (i5 & 2) != 0 ? null : reviewsSummary, (i5 & 4) != 0 ? RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE : restaurantDisplayType, (i5 & 8) != 0 ? EmptyList.f87280a : list9, (i5 & 16) != 0 ? null : showAllOutlet, (i5 & 32) != 0 ? false : z17, (i5 & 64) != 0 ? EmptyList.f87280a : list10, (i5 & 128) != 0 ? "" : str25, (i5 & 256) != 0 ? "" : str26, (i5 & 512) != 0 ? "" : str27, (i5 & 1024) != 0 ? null : helpCard, (i5 & Barcode.FORMAT_PDF417) != 0 ? null : categoryOrderValueConstraints, (i5 & 4096) != 0 ? false : z18, (i5 & 8192) != 0 ? false : z19, (i5 & 16384) != 0 ? null : externalRatings, (i5 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_INVALID.INSTANCE : ratingsDisplayPreference, (i5 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : backgroundImageOverlayInfo, (i5 & 131072) != 0 ? MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_INVALID.INSTANCE : menuPageDisplayType, (i5 & 262144) != 0 ? null : featuredSectionInfo, (i5 & 524288) == 0 ? str28 : "", (i5 & 1048576) != 0 ? false : z20, (i5 & 2097152) == 0 ? z21 : false, (i5 & 4194304) != 0 ? ByteString.f88811d : byteString);
    }

    public static StaticRestaurantInfo a(StaticRestaurantInfo staticRestaurantInfo, RestaurantSlugs restaurantSlugs, ToolTip toolTip, List list, List list2, UserLastRatingDetails userLastRatingDetails, PreOrderSlot preOrderSlot, RestaurantTakeawayInfo restaurantTakeawayInfo, List list3, HeaderBanner headerBanner, List list4, List list5, List list6, Accessibility accessibility, List list7, NearestOutletNudge nearestOutletNudge, Cta cta, DisabledInfo disabledInfo, Cta cta2, AdsUI adsUI, ReviewsSummary reviewsSummary, List list8, ShowAllOutlet showAllOutlet, List list9, HelpCard helpCard, CategoryOrderValueConstraints categoryOrderValueConstraints, ExternalRatings externalRatings, BackgroundImageOverlayInfo backgroundImageOverlayInfo, FeaturedSectionInfo featuredSectionInfo, ByteString byteString) {
        String str = staticRestaurantInfo.id;
        String str2 = staticRestaurantInfo.name;
        String str3 = staticRestaurantInfo.city;
        String str4 = staticRestaurantInfo.unique_id;
        String str5 = staticRestaurantInfo.cloudinary_image_id;
        String str6 = staticRestaurantInfo.address;
        String str7 = staticRestaurantInfo.locality;
        String str8 = staticRestaurantInfo.area_name;
        String str9 = staticRestaurantInfo.cost_for_two;
        String str10 = staticRestaurantInfo.cost_for_two_message;
        List<String> list10 = staticRestaurantInfo.cuisines;
        double d2 = staticRestaurantInfo.avg_rating;
        boolean z = staticRestaurantInfo.veg;
        boolean z2 = staticRestaurantInfo.favourite;
        long j2 = staticRestaurantInfo.parent_id;
        String str11 = staticRestaurantInfo.avg_rating_string;
        String str12 = staticRestaurantInfo.total_ratings_string;
        boolean z3 = staticRestaurantInfo.promoted;
        boolean z4 = staticRestaurantInfo.select;
        boolean z5 = staticRestaurantInfo.sld;
        String str13 = staticRestaurantInfo.slug_string;
        boolean z6 = staticRestaurantInfo.multi_outlet;
        boolean z7 = staticRestaurantInfo.third_party_address;
        String str14 = staticRestaurantInfo.third_party_vendor;
        String str15 = staticRestaurantInfo.new_user_default_string;
        boolean z8 = staticRestaurantInfo.is_preorderable;
        boolean z9 = staticRestaurantInfo.is_festive_preorder;
        boolean z10 = staticRestaurantInfo.is_cafe;
        String str16 = staticRestaurantInfo.unorderable_message;
        String str17 = staticRestaurantInfo.full_address;
        boolean z11 = staticRestaurantInfo.is_open;
        String str18 = staticRestaurantInfo.logo;
        int i2 = staticRestaurantInfo.total_ratings;
        String str19 = staticRestaurantInfo.type;
        String str20 = staticRestaurantInfo.similar_restaurant_available;
        boolean z12 = staticRestaurantInfo.is_slot_invalid;
        String str21 = staticRestaurantInfo.alt_text;
        RatingSlab ratingSlab = staticRestaurantInfo.rating_slab;
        String str22 = staticRestaurantInfo.availability_serviceability_message;
        boolean z13 = staticRestaurantInfo.has_healthy_items;
        RestaurantCategory restaurantCategory = staticRestaurantInfo.restaurant_category;
        String str23 = staticRestaurantInfo.background_image;
        boolean z14 = staticRestaurantInfo.has_bestseller_items;
        boolean z15 = staticRestaurantInfo.has_guiltfree_items;
        boolean z16 = staticRestaurantInfo.is_guiltfree_brand;
        String str24 = staticRestaurantInfo.brand_header_text;
        RestaurantDisplayType restaurantDisplayType = staticRestaurantInfo.display_type;
        boolean z17 = staticRestaurantInfo.is_newly_onboarded;
        String str25 = staticRestaurantInfo.area_postal_code;
        String str26 = staticRestaurantInfo.lat_long;
        String str27 = staticRestaurantInfo.restaurant_description;
        boolean z18 = staticRestaurantInfo.enable_menuv2_bulk_edit_quantity;
        boolean z19 = staticRestaurantInfo.has_kidscategory_items;
        RatingsDisplayPreference ratingsDisplayPreference = staticRestaurantInfo.ratings_display_preference;
        MenuPageDisplayType menuPageDisplayType = staticRestaurantInfo.menu_page_display_type;
        String str28 = staticRestaurantInfo.campaign_id;
        boolean z20 = staticRestaurantInfo.disable_search;
        boolean z21 = staticRestaurantInfo.has_bolt_items;
        staticRestaurantInfo.getClass();
        return new StaticRestaurantInfo(str, str2, str3, restaurantSlugs, str4, str5, str6, str7, str8, str9, str10, list10, d2, z, z2, j2, str11, str12, z3, z4, z5, toolTip, list, str13, z6, z7, str14, str15, list2, userLastRatingDetails, z8, preOrderSlot, z9, z10, restaurantTakeawayInfo, str16, str17, z11, list3, str18, i2, str19, str20, z12, headerBanner, list4, list5, list6, str21, accessibility, ratingSlab, str22, list7, z13, restaurantCategory, str23, z14, z15, z16, str24, nearestOutletNudge, cta, disabledInfo, cta2, adsUI, reviewsSummary, restaurantDisplayType, list8, showAllOutlet, z17, list9, str25, str26, str27, helpCard, categoryOrderValueConstraints, z18, z19, externalRatings, ratingsDisplayPreference, backgroundImageOverlayInfo, menuPageDisplayType, featuredSectionInfo, str28, z20, z21, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticRestaurantInfo)) {
            return false;
        }
        StaticRestaurantInfo staticRestaurantInfo = (StaticRestaurantInfo) obj;
        return Intrinsics.e(unknownFields(), staticRestaurantInfo.unknownFields()) && Intrinsics.e(this.id, staticRestaurantInfo.id) && Intrinsics.e(this.name, staticRestaurantInfo.name) && Intrinsics.e(this.city, staticRestaurantInfo.city) && Intrinsics.e(this.slugs, staticRestaurantInfo.slugs) && Intrinsics.e(this.unique_id, staticRestaurantInfo.unique_id) && Intrinsics.e(this.cloudinary_image_id, staticRestaurantInfo.cloudinary_image_id) && Intrinsics.e(this.address, staticRestaurantInfo.address) && Intrinsics.e(this.locality, staticRestaurantInfo.locality) && Intrinsics.e(this.area_name, staticRestaurantInfo.area_name) && Intrinsics.e(this.cost_for_two, staticRestaurantInfo.cost_for_two) && Intrinsics.e(this.cost_for_two_message, staticRestaurantInfo.cost_for_two_message) && Intrinsics.e(this.cuisines, staticRestaurantInfo.cuisines) && this.avg_rating == staticRestaurantInfo.avg_rating && this.veg == staticRestaurantInfo.veg && this.favourite == staticRestaurantInfo.favourite && this.parent_id == staticRestaurantInfo.parent_id && Intrinsics.e(this.avg_rating_string, staticRestaurantInfo.avg_rating_string) && Intrinsics.e(this.total_ratings_string, staticRestaurantInfo.total_ratings_string) && this.promoted == staticRestaurantInfo.promoted && this.select == staticRestaurantInfo.select && this.sld == staticRestaurantInfo.sld && Intrinsics.e(this.tool_tip, staticRestaurantInfo.tool_tip) && Intrinsics.e(this.ribbon, staticRestaurantInfo.ribbon) && Intrinsics.e(this.slug_string, staticRestaurantInfo.slug_string) && this.multi_outlet == staticRestaurantInfo.multi_outlet && this.third_party_address == staticRestaurantInfo.third_party_address && Intrinsics.e(this.third_party_vendor, staticRestaurantInfo.third_party_vendor) && Intrinsics.e(this.new_user_default_string, staticRestaurantInfo.new_user_default_string) && Intrinsics.e(this.rating_disposition_list, staticRestaurantInfo.rating_disposition_list) && Intrinsics.e(this.user_last_rating_details, staticRestaurantInfo.user_last_rating_details) && this.is_preorderable == staticRestaurantInfo.is_preorderable && Intrinsics.e(this.pre_order_slot, staticRestaurantInfo.pre_order_slot) && this.is_festive_preorder == staticRestaurantInfo.is_festive_preorder && this.is_cafe == staticRestaurantInfo.is_cafe && Intrinsics.e(this.takeaway_info, staticRestaurantInfo.takeaway_info) && Intrinsics.e(this.unorderable_message, staticRestaurantInfo.unorderable_message) && Intrinsics.e(this.full_address, staticRestaurantInfo.full_address) && this.is_open == staticRestaurantInfo.is_open && Intrinsics.e(this.labels, staticRestaurantInfo.labels) && Intrinsics.e(this.logo, staticRestaurantInfo.logo) && this.total_ratings == staticRestaurantInfo.total_ratings && Intrinsics.e(this.type, staticRestaurantInfo.type) && Intrinsics.e(this.similar_restaurant_available, staticRestaurantInfo.similar_restaurant_available) && this.is_slot_invalid == staticRestaurantInfo.is_slot_invalid && Intrinsics.e(this.header_banner, staticRestaurantInfo.header_banner) && Intrinsics.e(this.expectation_notifiers, staticRestaurantInfo.expectation_notifiers) && Intrinsics.e(this.trade_campaign_headers_v2, staticRestaurantInfo.trade_campaign_headers_v2) && Intrinsics.e(this.general_purpose_info_list_v2, staticRestaurantInfo.general_purpose_info_list_v2) && Intrinsics.e(this.alt_text, staticRestaurantInfo.alt_text) && Intrinsics.e(this.accessibility, staticRestaurantInfo.accessibility) && Intrinsics.e(this.rating_slab, staticRestaurantInfo.rating_slab) && Intrinsics.e(this.availability_serviceability_message, staticRestaurantInfo.availability_serviceability_message) && Intrinsics.e(this.attributes, staticRestaurantInfo.attributes) && this.has_healthy_items == staticRestaurantInfo.has_healthy_items && Intrinsics.e(this.restaurant_category, staticRestaurantInfo.restaurant_category) && Intrinsics.e(this.background_image, staticRestaurantInfo.background_image) && this.has_bestseller_items == staticRestaurantInfo.has_bestseller_items && this.has_guiltfree_items == staticRestaurantInfo.has_guiltfree_items && this.is_guiltfree_brand == staticRestaurantInfo.is_guiltfree_brand && Intrinsics.e(this.brand_header_text, staticRestaurantInfo.brand_header_text) && Intrinsics.e(this.nearest_outlet_nudge, staticRestaurantInfo.nearest_outlet_nudge) && Intrinsics.e(this.cta, staticRestaurantInfo.cta) && Intrinsics.e(this.disabled_info, staticRestaurantInfo.disabled_info) && Intrinsics.e(this.read_reviews_cta, staticRestaurantInfo.read_reviews_cta) && Intrinsics.e(this.differentiated_ui, staticRestaurantInfo.differentiated_ui) && Intrinsics.e(this.reviews_summary, staticRestaurantInfo.reviews_summary) && Intrinsics.e(this.display_type, staticRestaurantInfo.display_type) && Intrinsics.e(this.media_details, staticRestaurantInfo.media_details) && Intrinsics.e(this.show_all_outlet, staticRestaurantInfo.show_all_outlet) && this.is_newly_onboarded == staticRestaurantInfo.is_newly_onboarded && Intrinsics.e(this.creator_contents, staticRestaurantInfo.creator_contents) && Intrinsics.e(this.area_postal_code, staticRestaurantInfo.area_postal_code) && Intrinsics.e(this.lat_long, staticRestaurantInfo.lat_long) && Intrinsics.e(this.restaurant_description, staticRestaurantInfo.restaurant_description) && Intrinsics.e(this.help_card, staticRestaurantInfo.help_card) && Intrinsics.e(this.constraints, staticRestaurantInfo.constraints) && this.enable_menuv2_bulk_edit_quantity == staticRestaurantInfo.enable_menuv2_bulk_edit_quantity && this.has_kidscategory_items == staticRestaurantInfo.has_kidscategory_items && Intrinsics.e(this.external_ratings, staticRestaurantInfo.external_ratings) && Intrinsics.e(this.ratings_display_preference, staticRestaurantInfo.ratings_display_preference) && Intrinsics.e(this.background_image_overlay_info, staticRestaurantInfo.background_image_overlay_info) && Intrinsics.e(this.menu_page_display_type, staticRestaurantInfo.menu_page_display_type) && Intrinsics.e(this.featured_section_info, staticRestaurantInfo.featured_section_info) && Intrinsics.e(this.campaign_id, staticRestaurantInfo.campaign_id) && this.disable_search == staticRestaurantInfo.disable_search && this.has_bolt_items == staticRestaurantInfo.has_bolt_items;
    }

    public final Accessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final String getAlt_text() {
        return this.alt_text;
    }

    @NotNull
    public final String getArea_name() {
        return this.area_name;
    }

    @NotNull
    public final String getArea_postal_code() {
        return this.area_postal_code;
    }

    @NotNull
    public final List<RestAttributes> getAttributes() {
        return this.attributes;
    }

    @NotNull
    public final String getAvailability_serviceability_message() {
        return this.availability_serviceability_message;
    }

    public final double getAvg_rating() {
        return this.avg_rating;
    }

    @NotNull
    public final String getAvg_rating_string() {
        return this.avg_rating_string;
    }

    @NotNull
    public final String getBackground_image() {
        return this.background_image;
    }

    public final BackgroundImageOverlayInfo getBackground_image_overlay_info() {
        return this.background_image_overlay_info;
    }

    @NotNull
    public final String getBrand_header_text() {
        return this.brand_header_text;
    }

    @NotNull
    public final String getCampaign_id() {
        return this.campaign_id;
    }

    @NotNull
    public final String getCity() {
        return this.city;
    }

    @NotNull
    public final String getCloudinary_image_id() {
        return this.cloudinary_image_id;
    }

    public final CategoryOrderValueConstraints getConstraints() {
        return this.constraints;
    }

    @NotNull
    public final String getCost_for_two() {
        return this.cost_for_two;
    }

    @NotNull
    public final String getCost_for_two_message() {
        return this.cost_for_two_message;
    }

    @NotNull
    public final List<CreatorContent> getCreator_contents() {
        return this.creator_contents;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<String> getCuisines() {
        return this.cuisines;
    }

    public final AdsUI getDifferentiated_ui() {
        return this.differentiated_ui;
    }

    public final boolean getDisable_search() {
        return this.disable_search;
    }

    public final DisabledInfo getDisabled_info() {
        return this.disabled_info;
    }

    @NotNull
    public final RestaurantDisplayType getDisplay_type() {
        return this.display_type;
    }

    public final boolean getEnable_menuv2_bulk_edit_quantity() {
        return this.enable_menuv2_bulk_edit_quantity;
    }

    @NotNull
    public final List<ExpectationNotifier> getExpectation_notifiers() {
        return this.expectation_notifiers;
    }

    public final ExternalRatings getExternal_ratings() {
        return this.external_ratings;
    }

    public final boolean getFavourite() {
        return this.favourite;
    }

    public final FeaturedSectionInfo getFeatured_section_info() {
        return this.featured_section_info;
    }

    @NotNull
    public final String getFull_address() {
        return this.full_address;
    }

    @NotNull
    public final List<GeneralPurposeOuterInfo> getGeneral_purpose_info_list_v2() {
        return this.general_purpose_info_list_v2;
    }

    public final boolean getHas_bestseller_items() {
        return this.has_bestseller_items;
    }

    public final boolean getHas_bolt_items() {
        return this.has_bolt_items;
    }

    public final boolean getHas_guiltfree_items() {
        return this.has_guiltfree_items;
    }

    public final boolean getHas_healthy_items() {
        return this.has_healthy_items;
    }

    public final boolean getHas_kidscategory_items() {
        return this.has_kidscategory_items;
    }

    public final HeaderBanner getHeader_banner() {
        return this.header_banner;
    }

    public final HelpCard getHelp_card() {
        return this.help_card;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<RestaurantLabel> getLabels() {
        return this.labels;
    }

    @NotNull
    public final String getLat_long() {
        return this.lat_long;
    }

    @NotNull
    public final String getLocality() {
        return this.locality;
    }

    @NotNull
    public final String getLogo() {
        return this.logo;
    }

    @NotNull
    public final List<MediaDetails> getMedia_details() {
        return this.media_details;
    }

    @NotNull
    public final MenuPageDisplayType getMenu_page_display_type() {
        return this.menu_page_display_type;
    }

    public final boolean getMulti_outlet() {
        return this.multi_outlet;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final NearestOutletNudge getNearest_outlet_nudge() {
        return this.nearest_outlet_nudge;
    }

    @NotNull
    public final String getNew_user_default_string() {
        return this.new_user_default_string;
    }

    public final long getParent_id() {
        return this.parent_id;
    }

    public final PreOrderSlot getPre_order_slot() {
        return this.pre_order_slot;
    }

    public final boolean getPromoted() {
        return this.promoted;
    }

    @NotNull
    public final List<RatingDisposition> getRating_disposition_list() {
        return this.rating_disposition_list;
    }

    @NotNull
    public final RatingSlab getRating_slab() {
        return this.rating_slab;
    }

    @NotNull
    public final RatingsDisplayPreference getRatings_display_preference() {
        return this.ratings_display_preference;
    }

    public final Cta getRead_reviews_cta() {
        return this.read_reviews_cta;
    }

    @NotNull
    public final RestaurantCategory getRestaurant_category() {
        return this.restaurant_category;
    }

    @NotNull
    public final String getRestaurant_description() {
        return this.restaurant_description;
    }

    public final ReviewsSummary getReviews_summary() {
        return this.reviews_summary;
    }

    @NotNull
    public final List<Ribbon> getRibbon() {
        return this.ribbon;
    }

    public final boolean getSelect() {
        return this.select;
    }

    public final ShowAllOutlet getShow_all_outlet() {
        return this.show_all_outlet;
    }

    @NotNull
    public final String getSimilar_restaurant_available() {
        return this.similar_restaurant_available;
    }

    public final boolean getSld() {
        return this.sld;
    }

    @NotNull
    public final String getSlug_string() {
        return this.slug_string;
    }

    public final RestaurantSlugs getSlugs() {
        return this.slugs;
    }

    public final RestaurantTakeawayInfo getTakeaway_info() {
        return this.takeaway_info;
    }

    public final boolean getThird_party_address() {
        return this.third_party_address;
    }

    @NotNull
    public final String getThird_party_vendor() {
        return this.third_party_vendor;
    }

    public final ToolTip getTool_tip() {
        return this.tool_tip;
    }

    public final int getTotal_ratings() {
        return this.total_ratings;
    }

    @NotNull
    public final String getTotal_ratings_string() {
        return this.total_ratings_string;
    }

    @NotNull
    public final List<TradeCampaignHeader> getTrade_campaign_headers_v2() {
        return this.trade_campaign_headers_v2;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUnique_id() {
        return this.unique_id;
    }

    @NotNull
    public final String getUnorderable_message() {
        return this.unorderable_message;
    }

    public final UserLastRatingDetails getUser_last_rating_details() {
        return this.user_last_rating_details;
    }

    public final boolean getVeg() {
        return this.veg;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name), 37, this.city);
        RestaurantSlugs restaurantSlugs = this.slugs;
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.c(defpackage.w.c(defpackage.w.c(androidx.appcompat.widget.a1.b(this.avg_rating, androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iB + (restaurantSlugs != null ? restaurantSlugs.hashCode() : 0)) * 37, 37, this.unique_id), 37, this.cloudinary_image_id), 37, this.address), 37, this.locality), 37, this.area_name), 37, this.cost_for_two), 37, this.cost_for_two_message), 37, this.cuisines), 37), 37, this.veg), 37, this.favourite), 37, this.parent_id), 37, this.avg_rating_string), 37, this.total_ratings_string), 37, this.promoted), 37, this.select), 37, this.sld);
        ToolTip toolTip = this.tool_tip;
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.d((iC + (toolTip != null ? toolTip.hashCode() : 0)) * 37, 37, this.ribbon), 37, this.slug_string), 37, this.multi_outlet), 37, this.third_party_address), 37, this.third_party_vendor), 37, this.new_user_default_string), 37, this.rating_disposition_list);
        UserLastRatingDetails userLastRatingDetails = this.user_last_rating_details;
        int iC2 = defpackage.w.c((iD + (userLastRatingDetails != null ? userLastRatingDetails.hashCode() : 0)) * 37, 37, this.is_preorderable);
        PreOrderSlot preOrderSlot = this.pre_order_slot;
        int iC3 = defpackage.w.c(defpackage.w.c((iC2 + (preOrderSlot != null ? preOrderSlot.hashCode() : 0)) * 37, 37, this.is_festive_preorder), 37, this.is_cafe);
        RestaurantTakeawayInfo restaurantTakeawayInfo = this.takeaway_info;
        int iC4 = defpackage.w.c(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.total_ratings, defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.b(defpackage.w.b((iC3 + (restaurantTakeawayInfo != null ? restaurantTakeawayInfo.hashCode() : 0)) * 37, 37, this.unorderable_message), 37, this.full_address), 37, this.is_open), 37, this.labels), 37, this.logo), 37), 37, this.type), 37, this.similar_restaurant_available), 37, this.is_slot_invalid);
        HeaderBanner headerBanner = this.header_banner;
        int iB2 = defpackage.w.b(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iC4 + (headerBanner != null ? headerBanner.hashCode() : 0)) * 37, 37, this.expectation_notifiers), 37, this.trade_campaign_headers_v2), 37, this.general_purpose_info_list_v2), 37, this.alt_text);
        Accessibility accessibility = this.accessibility;
        int iB3 = defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.b((this.restaurant_category.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b((this.rating_slab.hashCode() + ((iB2 + (accessibility != null ? accessibility.hashCode() : 0)) * 37)) * 37, 37, this.availability_serviceability_message), 37, this.attributes), 37, this.has_healthy_items)) * 37, 37, this.background_image), 37, this.has_bestseller_items), 37, this.has_guiltfree_items), 37, this.is_guiltfree_brand), 37, this.brand_header_text);
        NearestOutletNudge nearestOutletNudge = this.nearest_outlet_nudge;
        int iHashCode = (iB3 + (nearestOutletNudge != null ? nearestOutletNudge.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode2 = (iHashCode + (cta != null ? cta.hashCode() : 0)) * 37;
        DisabledInfo disabledInfo = this.disabled_info;
        int iHashCode3 = (iHashCode2 + (disabledInfo != null ? disabledInfo.hashCode() : 0)) * 37;
        Cta cta2 = this.read_reviews_cta;
        int iHashCode4 = (iHashCode3 + (cta2 != null ? cta2.hashCode() : 0)) * 37;
        AdsUI adsUI = this.differentiated_ui;
        int iHashCode5 = (iHashCode4 + (adsUI != null ? adsUI.hashCode() : 0)) * 37;
        ReviewsSummary reviewsSummary = this.reviews_summary;
        int iD2 = androidx.camera.camera2.internal.l.d((this.display_type.hashCode() + ((iHashCode5 + (reviewsSummary != null ? reviewsSummary.hashCode() : 0)) * 37)) * 37, 37, this.media_details);
        ShowAllOutlet showAllOutlet = this.show_all_outlet;
        int iB4 = defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.c((iD2 + (showAllOutlet != null ? showAllOutlet.hashCode() : 0)) * 37, 37, this.is_newly_onboarded), 37, this.creator_contents), 37, this.area_postal_code), 37, this.lat_long), 37, this.restaurant_description);
        HelpCard helpCard = this.help_card;
        int iHashCode6 = (iB4 + (helpCard != null ? helpCard.hashCode() : 0)) * 37;
        CategoryOrderValueConstraints categoryOrderValueConstraints = this.constraints;
        int iC5 = defpackage.w.c(defpackage.w.c((iHashCode6 + (categoryOrderValueConstraints != null ? categoryOrderValueConstraints.hashCode() : 0)) * 37, 37, this.enable_menuv2_bulk_edit_quantity), 37, this.has_kidscategory_items);
        ExternalRatings externalRatings = this.external_ratings;
        int iHashCode7 = (this.ratings_display_preference.hashCode() + ((iC5 + (externalRatings != null ? externalRatings.hashCode() : 0)) * 37)) * 37;
        BackgroundImageOverlayInfo backgroundImageOverlayInfo = this.background_image_overlay_info;
        int iHashCode8 = (this.menu_page_display_type.hashCode() + ((iHashCode7 + (backgroundImageOverlayInfo != null ? backgroundImageOverlayInfo.hashCode() : 0)) * 37)) * 37;
        FeaturedSectionInfo featuredSectionInfo = this.featured_section_info;
        int iHashCode9 = Boolean.hashCode(this.has_bolt_items) + defpackage.w.c(defpackage.w.b((iHashCode8 + (featuredSectionInfo != null ? featuredSectionInfo.hashCode() : 0)) * 37, 37, this.campaign_id), 37, this.disable_search);
        this.hashCode = iHashCode9;
        return iHashCode9;
    }

    /* JADX INFO: renamed from: is_cafe, reason: from getter */
    public final boolean getIs_cafe() {
        return this.is_cafe;
    }

    /* JADX INFO: renamed from: is_festive_preorder, reason: from getter */
    public final boolean getIs_festive_preorder() {
        return this.is_festive_preorder;
    }

    /* JADX INFO: renamed from: is_guiltfree_brand, reason: from getter */
    public final boolean getIs_guiltfree_brand() {
        return this.is_guiltfree_brand;
    }

    /* JADX INFO: renamed from: is_newly_onboarded, reason: from getter */
    public final boolean getIs_newly_onboarded() {
        return this.is_newly_onboarded;
    }

    /* JADX INFO: renamed from: is_open, reason: from getter */
    public final boolean getIs_open() {
        return this.is_open;
    }

    /* JADX INFO: renamed from: is_preorderable, reason: from getter */
    public final boolean getIs_preorderable() {
        return this.is_preorderable;
    }

    /* JADX INFO: renamed from: is_slot_invalid, reason: from getter */
    public final boolean getIs_slot_invalid() {
        return this.is_slot_invalid;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.v("city=", Internal.sanitize(this.city), arrayList);
        RestaurantSlugs restaurantSlugs = this.slugs;
        if (restaurantSlugs != null) {
            arrayList.add("slugs=" + restaurantSlugs);
        }
        com.google.android.gms.internal.ads.a.v("unique_id=", Internal.sanitize(this.unique_id), arrayList);
        com.google.android.gms.internal.ads.a.v("cloudinary_image_id=", Internal.sanitize(this.cloudinary_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("address=", Internal.sanitize(this.address), arrayList);
        com.google.android.gms.internal.ads.a.v("locality=", Internal.sanitize(this.locality), arrayList);
        com.google.android.gms.internal.ads.a.v("area_name=", Internal.sanitize(this.area_name), arrayList);
        com.google.android.gms.internal.ads.a.v("cost_for_two=", Internal.sanitize(this.cost_for_two), arrayList);
        com.google.android.gms.internal.ads.a.v("cost_for_two_message=", Internal.sanitize(this.cost_for_two_message), arrayList);
        if (!this.cuisines.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("cuisines=", Internal.sanitize(this.cuisines), arrayList);
        }
        com.appsflyer.internal.k.t("avg_rating=", this.avg_rating, arrayList);
        com.appsflyer.internal.k.y("veg=", arrayList, this.veg);
        com.appsflyer.internal.k.y("favourite=", arrayList, this.favourite);
        com.google.android.gms.internal.ads.a.o(this.parent_id, "parent_id=", arrayList);
        com.google.android.gms.internal.ads.a.v("avg_rating_string=", Internal.sanitize(this.avg_rating_string), arrayList);
        com.google.android.gms.internal.ads.a.v("total_ratings_string=", Internal.sanitize(this.total_ratings_string), arrayList);
        com.appsflyer.internal.k.y("promoted=", arrayList, this.promoted);
        com.appsflyer.internal.k.y("select=", arrayList, this.select);
        com.appsflyer.internal.k.y("sld=", arrayList, this.sld);
        ToolTip toolTip = this.tool_tip;
        if (toolTip != null) {
            arrayList.add("tool_tip=" + toolTip);
        }
        if (!this.ribbon.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("ribbon=", arrayList, this.ribbon);
        }
        com.google.android.gms.internal.ads.a.v("slug_string=", Internal.sanitize(this.slug_string), arrayList);
        com.appsflyer.internal.k.y("multi_outlet=", arrayList, this.multi_outlet);
        com.appsflyer.internal.k.y("third_party_address=", arrayList, this.third_party_address);
        com.google.android.gms.internal.ads.a.v("third_party_vendor=", Internal.sanitize(this.third_party_vendor), arrayList);
        com.google.android.gms.internal.ads.a.v("new_user_default_string=", Internal.sanitize(this.new_user_default_string), arrayList);
        if (!this.rating_disposition_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("rating_disposition_list=", arrayList, this.rating_disposition_list);
        }
        UserLastRatingDetails userLastRatingDetails = this.user_last_rating_details;
        if (userLastRatingDetails != null) {
            arrayList.add("user_last_rating_details=" + userLastRatingDetails);
        }
        com.appsflyer.internal.k.y("is_preorderable=", arrayList, this.is_preorderable);
        PreOrderSlot preOrderSlot = this.pre_order_slot;
        if (preOrderSlot != null) {
            arrayList.add("pre_order_slot=" + preOrderSlot);
        }
        com.appsflyer.internal.k.y("is_festive_preorder=", arrayList, this.is_festive_preorder);
        com.appsflyer.internal.k.y("is_cafe=", arrayList, this.is_cafe);
        RestaurantTakeawayInfo restaurantTakeawayInfo = this.takeaway_info;
        if (restaurantTakeawayInfo != null) {
            arrayList.add("takeaway_info=" + restaurantTakeawayInfo);
        }
        com.google.android.gms.internal.ads.a.v("unorderable_message=", Internal.sanitize(this.unorderable_message), arrayList);
        com.google.android.gms.internal.ads.a.v("full_address=", Internal.sanitize(this.full_address), arrayList);
        com.appsflyer.internal.k.y("is_open=", arrayList, this.is_open);
        if (!this.labels.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("labels=", arrayList, this.labels);
        }
        com.google.android.gms.internal.ads.a.v("logo=", Internal.sanitize(this.logo), arrayList);
        com.appsflyer.internal.k.q(this.total_ratings, "total_ratings=", arrayList);
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("similar_restaurant_available=", Internal.sanitize(this.similar_restaurant_available), arrayList);
        com.appsflyer.internal.k.y("is_slot_invalid=", arrayList, this.is_slot_invalid);
        HeaderBanner headerBanner = this.header_banner;
        if (headerBanner != null) {
            arrayList.add("header_banner=" + headerBanner);
        }
        if (!this.expectation_notifiers.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("expectation_notifiers=", arrayList, this.expectation_notifiers);
        }
        if (!this.trade_campaign_headers_v2.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("trade_campaign_headers_v2=", arrayList, this.trade_campaign_headers_v2);
        }
        if (!this.general_purpose_info_list_v2.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("general_purpose_info_list_v2=", arrayList, this.general_purpose_info_list_v2);
        }
        com.google.android.gms.internal.ads.a.v("alt_text=", Internal.sanitize(this.alt_text), arrayList);
        Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            arrayList.add("accessibility=" + accessibility);
        }
        arrayList.add("rating_slab=" + this.rating_slab);
        com.google.android.gms.internal.ads.a.v("availability_serviceability_message=", Internal.sanitize(this.availability_serviceability_message), arrayList);
        if (!this.attributes.isEmpty()) {
            com.google.android.gms.internal.ads.a.w(Constants.SessionReplay.URL_ATTRIBUTES_PARAM, arrayList, this.attributes);
        }
        com.appsflyer.internal.k.y("has_healthy_items=", arrayList, this.has_healthy_items);
        arrayList.add("restaurant_category=" + this.restaurant_category);
        com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
        com.appsflyer.internal.k.y("has_bestseller_items=", arrayList, this.has_bestseller_items);
        com.appsflyer.internal.k.y("has_guiltfree_items=", arrayList, this.has_guiltfree_items);
        com.appsflyer.internal.k.y("is_guiltfree_brand=", arrayList, this.is_guiltfree_brand);
        com.google.android.gms.internal.ads.a.v("brand_header_text=", Internal.sanitize(this.brand_header_text), arrayList);
        NearestOutletNudge nearestOutletNudge = this.nearest_outlet_nudge;
        if (nearestOutletNudge != null) {
            arrayList.add("nearest_outlet_nudge=" + nearestOutletNudge);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        DisabledInfo disabledInfo = this.disabled_info;
        if (disabledInfo != null) {
            arrayList.add("disabled_info=" + disabledInfo);
        }
        Cta cta2 = this.read_reviews_cta;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("read_reviews_cta=", cta2, arrayList);
        }
        AdsUI adsUI = this.differentiated_ui;
        if (adsUI != null) {
            arrayList.add("differentiated_ui=" + adsUI);
        }
        ReviewsSummary reviewsSummary = this.reviews_summary;
        if (reviewsSummary != null) {
            arrayList.add("reviews_summary=" + reviewsSummary);
        }
        arrayList.add("display_type=" + this.display_type);
        if (!this.media_details.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("media_details=", arrayList, this.media_details);
        }
        ShowAllOutlet showAllOutlet = this.show_all_outlet;
        if (showAllOutlet != null) {
            arrayList.add("show_all_outlet=" + showAllOutlet);
        }
        com.appsflyer.internal.k.y("is_newly_onboarded=", arrayList, this.is_newly_onboarded);
        if (!this.creator_contents.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("creator_contents=", arrayList, this.creator_contents);
        }
        com.google.android.gms.internal.ads.a.v("area_postal_code=", Internal.sanitize(this.area_postal_code), arrayList);
        com.google.android.gms.internal.ads.a.v("lat_long=", Internal.sanitize(this.lat_long), arrayList);
        com.google.android.gms.internal.ads.a.v("restaurant_description=", Internal.sanitize(this.restaurant_description), arrayList);
        HelpCard helpCard = this.help_card;
        if (helpCard != null) {
            arrayList.add("help_card=" + helpCard);
        }
        CategoryOrderValueConstraints categoryOrderValueConstraints = this.constraints;
        if (categoryOrderValueConstraints != null) {
            arrayList.add("constraints=" + categoryOrderValueConstraints);
        }
        com.appsflyer.internal.k.y("enable_menuv2_bulk_edit_quantity=", arrayList, this.enable_menuv2_bulk_edit_quantity);
        com.appsflyer.internal.k.y("has_kidscategory_items=", arrayList, this.has_kidscategory_items);
        ExternalRatings externalRatings = this.external_ratings;
        if (externalRatings != null) {
            arrayList.add("external_ratings=" + externalRatings);
        }
        arrayList.add("ratings_display_preference=" + this.ratings_display_preference);
        BackgroundImageOverlayInfo backgroundImageOverlayInfo = this.background_image_overlay_info;
        if (backgroundImageOverlayInfo != null) {
            arrayList.add("background_image_overlay_info=" + backgroundImageOverlayInfo);
        }
        arrayList.add("menu_page_display_type=" + this.menu_page_display_type);
        FeaturedSectionInfo featuredSectionInfo = this.featured_section_info;
        if (featuredSectionInfo != null) {
            arrayList.add("featured_section_info=" + featuredSectionInfo);
        }
        com.google.android.gms.internal.ads.a.v("campaign_id=", Internal.sanitize(this.campaign_id), arrayList);
        com.appsflyer.internal.k.y("disable_search=", arrayList, this.disable_search);
        com.appsflyer.internal.k.y("has_bolt_items=", arrayList, this.has_bolt_items);
        return CollectionsKt.b0(arrayList, ", ", "StaticRestaurantInfo{", "}", null, 56);
    }

    public StaticRestaurantInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, false, false, 0L, null, null, false, false, false, null, null, null, false, false, null, null, null, null, false, null, false, false, null, null, null, false, null, null, 0, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, false, null, null, null, null, null, null, false, false, null, -1, -1, 8388607, null);
    }

    public StaticRestaurantInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, RestaurantSlugs restaurantSlugs, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull List<String> list, double d2, boolean z, boolean z2, long j2, @NotNull String str11, @NotNull String str12, boolean z3, boolean z4, boolean z5, ToolTip toolTip, @NotNull List<Ribbon> list2, @NotNull String str13, boolean z6, boolean z7, @NotNull String str14, @NotNull String str15, @NotNull List<RatingDisposition> list3, UserLastRatingDetails userLastRatingDetails, boolean z8, PreOrderSlot preOrderSlot, boolean z9, boolean z10, RestaurantTakeawayInfo restaurantTakeawayInfo, @NotNull String str16, @NotNull String str17, boolean z11, @NotNull List<RestaurantLabel> list4, @NotNull String str18, int i2, @NotNull String str19, @NotNull String str20, boolean z12, HeaderBanner headerBanner, @NotNull List<ExpectationNotifier> list5, @NotNull List<TradeCampaignHeader> list6, @NotNull List<GeneralPurposeOuterInfo> list7, @NotNull String str21, Accessibility accessibility, @NotNull RatingSlab ratingSlab, @NotNull String str22, @NotNull List<RestAttributes> list8, boolean z13, @NotNull RestaurantCategory restaurantCategory, @NotNull String str23, boolean z14, boolean z15, boolean z16, @NotNull String str24, NearestOutletNudge nearestOutletNudge, Cta cta, DisabledInfo disabledInfo, Cta cta2, AdsUI adsUI, ReviewsSummary reviewsSummary, @NotNull RestaurantDisplayType restaurantDisplayType, @NotNull List<MediaDetails> list9, ShowAllOutlet showAllOutlet, boolean z17, @NotNull List<CreatorContent> list10, @NotNull String str25, @NotNull String str26, @NotNull String str27, HelpCard helpCard, CategoryOrderValueConstraints categoryOrderValueConstraints, boolean z18, boolean z19, ExternalRatings externalRatings, @NotNull RatingsDisplayPreference ratingsDisplayPreference, BackgroundImageOverlayInfo backgroundImageOverlayInfo, @NotNull MenuPageDisplayType menuPageDisplayType, FeaturedSectionInfo featuredSectionInfo, @NotNull String str28, boolean z20, boolean z21, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = str2;
        this.city = str3;
        this.slugs = restaurantSlugs;
        this.unique_id = str4;
        this.cloudinary_image_id = str5;
        this.address = str6;
        this.locality = str7;
        this.area_name = str8;
        this.cost_for_two = str9;
        this.cost_for_two_message = str10;
        this.avg_rating = d2;
        this.veg = z;
        this.favourite = z2;
        this.parent_id = j2;
        this.avg_rating_string = str11;
        this.total_ratings_string = str12;
        this.promoted = z3;
        this.select = z4;
        this.sld = z5;
        this.tool_tip = toolTip;
        this.slug_string = str13;
        this.multi_outlet = z6;
        this.third_party_address = z7;
        this.third_party_vendor = str14;
        this.new_user_default_string = str15;
        this.user_last_rating_details = userLastRatingDetails;
        this.is_preorderable = z8;
        this.pre_order_slot = preOrderSlot;
        this.is_festive_preorder = z9;
        this.is_cafe = z10;
        this.takeaway_info = restaurantTakeawayInfo;
        this.unorderable_message = str16;
        this.full_address = str17;
        this.is_open = z11;
        this.logo = str18;
        this.total_ratings = i2;
        this.type = str19;
        this.similar_restaurant_available = str20;
        this.is_slot_invalid = z12;
        this.header_banner = headerBanner;
        this.alt_text = str21;
        this.accessibility = accessibility;
        this.rating_slab = ratingSlab;
        this.availability_serviceability_message = str22;
        this.has_healthy_items = z13;
        this.restaurant_category = restaurantCategory;
        this.background_image = str23;
        this.has_bestseller_items = z14;
        this.has_guiltfree_items = z15;
        this.is_guiltfree_brand = z16;
        this.brand_header_text = str24;
        this.nearest_outlet_nudge = nearestOutletNudge;
        this.cta = cta;
        this.disabled_info = disabledInfo;
        this.read_reviews_cta = cta2;
        this.differentiated_ui = adsUI;
        this.reviews_summary = reviewsSummary;
        this.display_type = restaurantDisplayType;
        this.show_all_outlet = showAllOutlet;
        this.is_newly_onboarded = z17;
        this.area_postal_code = str25;
        this.lat_long = str26;
        this.restaurant_description = str27;
        this.help_card = helpCard;
        this.constraints = categoryOrderValueConstraints;
        this.enable_menuv2_bulk_edit_quantity = z18;
        this.has_kidscategory_items = z19;
        this.external_ratings = externalRatings;
        this.ratings_display_preference = ratingsDisplayPreference;
        this.background_image_overlay_info = backgroundImageOverlayInfo;
        this.menu_page_display_type = menuPageDisplayType;
        this.featured_section_info = featuredSectionInfo;
        this.campaign_id = str28;
        this.disable_search = z20;
        this.has_bolt_items = z21;
        this.cuisines = Internal.immutableCopyOf("cuisines", list);
        this.ribbon = Internal.immutableCopyOf("ribbon", list2);
        this.rating_disposition_list = Internal.immutableCopyOf("rating_disposition_list", list3);
        this.labels = Internal.immutableCopyOf("labels", list4);
        this.expectation_notifiers = Internal.immutableCopyOf("expectation_notifiers", list5);
        this.trade_campaign_headers_v2 = Internal.immutableCopyOf("trade_campaign_headers_v2", list6);
        this.general_purpose_info_list_v2 = Internal.immutableCopyOf("general_purpose_info_list_v2", list7);
        this.attributes = Internal.immutableCopyOf(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, list8);
        this.media_details = Internal.immutableCopyOf("media_details", list9);
        this.creator_contents = Internal.immutableCopyOf("creator_contents", list10);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/StaticRestaurantInfo$Accessibility;", "Lcom/squareup/wire/Message;", "", "", "alt_text", "alt_text_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getAlt_text", "()Ljava/lang/String;", "getAlt_text_cta", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Accessibility extends Message {

        @NotNull
        public static final ProtoAdapter<Accessibility> ADAPTER = new rc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Accessibility.class), "type.googleapis.com/swiggy.presentation.food.v2.StaticRestaurantInfo.Accessibility", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String alt_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altTextCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String alt_text_cta;

        public /* synthetic */ Accessibility(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Accessibility a(Accessibility accessibility, ByteString byteString) {
            String str = accessibility.alt_text;
            String str2 = accessibility.alt_text_cta;
            accessibility.getClass();
            return new Accessibility(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Accessibility)) {
                return false;
            }
            Accessibility accessibility = (Accessibility) obj;
            return Intrinsics.e(unknownFields(), accessibility.unknownFields()) && Intrinsics.e(this.alt_text, accessibility.alt_text) && Intrinsics.e(this.alt_text_cta, accessibility.alt_text_cta);
        }

        @NotNull
        public final String getAlt_text() {
            return this.alt_text;
        }

        @NotNull
        public final String getAlt_text_cta() {
            return this.alt_text_cta;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.alt_text_cta.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.alt_text);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("alt_text=", Internal.sanitize(this.alt_text), arrayList);
            com.google.android.gms.internal.ads.a.v("alt_text_cta=", Internal.sanitize(this.alt_text_cta), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Accessibility{", "}", null, 56);
        }

        public Accessibility() {
            this(null, null, null, 7, null);
        }

        public Accessibility(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.alt_text = str;
            this.alt_text_cta = str2;
        }
    }
}
