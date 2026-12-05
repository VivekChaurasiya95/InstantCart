package com.swiggy.presentation.food.v2;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.cms.catalogintelligence.entityattributes.v1.ItemCartCategoryType;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TextWithLimiter;
import com.swiggy.gandalf.widgets.v2.VideoCardInfo;
import com.swiggy.sand.badges.v1.BadgesEntityResponse;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
@Metadata(d1 = {"\u0000±\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0003\b\u0097\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0099\u0002B\u0084\b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\f\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\f\u0012\b\b\u0002\u0010\"\u001a\u00020\t\u0012\b\b\u0002\u0010$\u001a\u00020#\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020#\u0012\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0015\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\b\b\u0002\u00100\u001a\u00020\u0003\u0012\b\b\u0002\u00101\u001a\u00020\u0003\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0015\u0012\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020+0\u0015\u0012\b\b\u0002\u00107\u001a\u00020#\u0012\b\b\u0002\u00109\u001a\u000208\u0012\b\b\u0002\u0010;\u001a\u00020:\u0012\b\b\u0002\u0010<\u001a\u00020#\u0012\b\b\u0002\u0010=\u001a\u00020#\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\u000e\b\u0002\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u0015\u0012\u000e\b\u0002\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u0015\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D\u0012\b\b\u0002\u0010F\u001a\u00020\t\u0012\b\b\u0002\u0010H\u001a\u00020G\u0012\b\b\u0002\u0010I\u001a\u00020#\u0012\b\b\u0002\u0010J\u001a\u00020#\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010K\u0012\b\b\u0002\u0010M\u001a\u00020\u0003\u0012\b\b\u0002\u0010N\u001a\u00020\u0003\u0012\b\b\u0002\u0010O\u001a\u00020\u0003\u0012\b\b\u0002\u0010P\u001a\u00020#\u0012\b\b\u0002\u0010Q\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u0015\u0012\u000e\b\u0002\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015\u0012\b\b\u0002\u0010U\u001a\u00020#\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010V\u0012\b\b\u0002\u0010X\u001a\u00020\u0003\u0012\b\b\u0002\u0010Y\u001a\u00020\u0003\u0012\n\b\u0002\u0010[\u001a\u0004\u0018\u00010Z\u0012\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\\\u0012\u000e\b\u0002\u0010^\u001a\b\u0012\u0004\u0012\u00020R0\u0015\u0012\b\b\u0002\u0010_\u001a\u00020#\u0012\b\b\u0002\u0010`\u001a\u00020\u0003\u0012\b\b\u0002\u0010a\u001a\u00020\u0003\u0012\n\b\u0002\u0010c\u001a\u0004\u0018\u00010b\u0012\b\b\u0002\u0010d\u001a\u00020#\u0012\n\b\u0002\u0010f\u001a\u0004\u0018\u00010e\u0012\b\b\u0002\u0010g\u001a\u00020\f\u0012\b\b\u0002\u0010i\u001a\u00020h\u0012\b\b\u0002\u0010j\u001a\u00020\u0003\u0012\b\b\u0002\u0010k\u001a\u00020\u0003\u0012\n\b\u0002\u0010m\u001a\u0004\u0018\u00010l\u0012\n\b\u0002\u0010o\u001a\u0004\u0018\u00010n\u0012\n\b\u0002\u0010q\u001a\u0004\u0018\u00010p\u0012\n\b\u0002\u0010s\u001a\u0004\u0018\u00010r\u0012\n\b\u0002\u0010u\u001a\u0004\u0018\u00010t\u0012\n\b\u0002\u0010w\u001a\u0004\u0018\u00010v\u0012\b\b\u0002\u0010x\u001a\u00020#\u0012\u000e\b\u0002\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015\u0012\u000e\b\u0002\u0010{\u001a\b\u0012\u0004\u0012\u00020z0\u0015\u0012\b\b\u0002\u0010|\u001a\u00020#\u0012\n\b\u0002\u0010~\u001a\u0004\u0018\u00010}\u0012\u0015\b\u0002\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u007f\u0012\f\b\u0002\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u0001\u0012\n\b\u0002\u0010\u0084\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001d\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0004\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001d\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0005\u0010\u0087\u0001\u001a\u0006\b\u008a\u0001\u0010\u0089\u0001R\u001d\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0006\u0010\u0087\u0001\u001a\u0006\b\u008b\u0001\u0010\u0089\u0001R\u001d\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0007\u0010\u0087\u0001\u001a\u0006\b\u008c\u0001\u0010\u0089\u0001R\u001d\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\b\u0010\u0087\u0001\u001a\u0006\b\u008d\u0001\u0010\u0089\u0001R\u001d\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\n\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u000b\u0010\u008e\u0001\u001a\u0005\b\u000b\u0010\u0090\u0001R\u001d\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\r\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001d\u0010\u000e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u000e\u0010\u0091\u0001\u001a\u0006\b\u0094\u0001\u0010\u0093\u0001R\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0010\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0012\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001d\u0010\u0013\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0013\u0010\u008e\u0001\u001a\u0006\b\u009b\u0001\u0010\u0090\u0001R\u001d\u0010\u0014\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0014\u0010\u008e\u0001\u001a\u0006\b\u009c\u0001\u0010\u0090\u0001R\u001d\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0018\u0010\u0087\u0001\u001a\u0006\b\u009d\u0001\u0010\u0089\u0001R\u001d\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0019\u0010\u0087\u0001\u001a\u0006\b\u009e\u0001\u0010\u0089\u0001R\u001f\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001b\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R\u001d\u0010\u001c\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001c\u0010\u0091\u0001\u001a\u0006\b¢\u0001\u0010\u0093\u0001R\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001e\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R\u001d\u0010\u001f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001f\u0010\u0087\u0001\u001a\u0006\b¦\u0001\u0010\u0089\u0001R\u001d\u0010 \u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b \u0010\u0087\u0001\u001a\u0006\b§\u0001\u0010\u0089\u0001R\u001d\u0010!\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b!\u0010\u0091\u0001\u001a\u0006\b¨\u0001\u0010\u0093\u0001R\u001d\u0010\"\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\"\u0010\u008e\u0001\u001a\u0006\b©\u0001\u0010\u0090\u0001R\u001d\u0010$\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b$\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R\u001d\u0010%\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b%\u0010\u0087\u0001\u001a\u0006\b\u00ad\u0001\u0010\u0089\u0001R\u001d\u0010&\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b&\u0010\u0087\u0001\u001a\u0006\b®\u0001\u0010\u0089\u0001R\u001d\u0010'\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b'\u0010\u0087\u0001\u001a\u0006\b¯\u0001\u0010\u0089\u0001R\u001d\u0010(\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b(\u0010ª\u0001\u001a\u0006\b°\u0001\u0010¬\u0001R\u001f\u0010,\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b,\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001R\u001d\u0010-\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b-\u0010\u0087\u0001\u001a\u0006\b´\u0001\u0010\u0089\u0001R\u001f\u0010/\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b/\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R\u001d\u00100\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b0\u0010\u0087\u0001\u001a\u0006\b¸\u0001\u0010\u0089\u0001R\u001d\u00101\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b1\u0010\u0087\u0001\u001a\u0006\b¹\u0001\u0010\u0089\u0001R\u001f\u00103\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b3\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R\u001c\u00107\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b7\u0010ª\u0001\u001a\u0005\b7\u0010¬\u0001R\u001d\u00109\u001a\u0002088\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b9\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001R\u001d\u0010;\u001a\u00020:8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b;\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u001c\u0010<\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b<\u0010ª\u0001\u001a\u0005\b<\u0010¬\u0001R\u001c\u0010=\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b=\u0010ª\u0001\u001a\u0005\b=\u0010¬\u0001R\u001f\u0010?\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b?\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u001f\u0010E\u001a\u0004\u0018\u00010D8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bE\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R\u001d\u0010F\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bF\u0010\u008e\u0001\u001a\u0006\bÉ\u0001\u0010\u0090\u0001R\u001d\u0010H\u001a\u00020G8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bH\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001R\u001c\u0010I\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bI\u0010ª\u0001\u001a\u0005\bI\u0010¬\u0001R\u001d\u0010J\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bJ\u0010ª\u0001\u001a\u0006\bÍ\u0001\u0010¬\u0001R\u001f\u0010L\u001a\u0004\u0018\u00010K8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bL\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R\u001d\u0010M\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bM\u0010\u0087\u0001\u001a\u0006\bÑ\u0001\u0010\u0089\u0001R\u001d\u0010N\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bN\u0010\u0087\u0001\u001a\u0006\bÒ\u0001\u0010\u0089\u0001R\u001d\u0010O\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bO\u0010\u0087\u0001\u001a\u0006\bÓ\u0001\u0010\u0089\u0001R\u001c\u0010P\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bP\u0010ª\u0001\u001a\u0005\bP\u0010¬\u0001R\u001d\u0010Q\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bQ\u0010\u0087\u0001\u001a\u0006\bÔ\u0001\u0010\u0089\u0001R\u001d\u0010U\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bU\u0010ª\u0001\u001a\u0006\bÕ\u0001\u0010¬\u0001R\u001f\u0010W\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bW\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R\u001d\u0010X\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bX\u0010\u0087\u0001\u001a\u0006\bÙ\u0001\u0010\u0089\u0001R\u001d\u0010Y\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bY\u0010\u0087\u0001\u001a\u0006\bÚ\u0001\u0010\u0089\u0001R\u001f\u0010[\u001a\u0004\u0018\u00010Z8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b[\u0010Û\u0001\u001a\u0006\bÜ\u0001\u0010Ý\u0001R\u001f\u0010]\u001a\u0004\u0018\u00010\\8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b]\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001R\u001c\u0010_\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b_\u0010ª\u0001\u001a\u0005\b_\u0010¬\u0001R\u001d\u0010`\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b`\u0010\u0087\u0001\u001a\u0006\bá\u0001\u0010\u0089\u0001R\u001d\u0010a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\ba\u0010\u0087\u0001\u001a\u0006\bâ\u0001\u0010\u0089\u0001R\u001f\u0010c\u001a\u0004\u0018\u00010b8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bc\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001R\u001d\u0010d\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bd\u0010ª\u0001\u001a\u0006\bæ\u0001\u0010¬\u0001R\u001f\u0010f\u001a\u0004\u0018\u00010e8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bf\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001R\u001d\u0010g\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bg\u0010\u0091\u0001\u001a\u0006\bê\u0001\u0010\u0093\u0001R\u001d\u0010i\u001a\u00020h8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bi\u0010ë\u0001\u001a\u0006\bì\u0001\u0010í\u0001R\u001d\u0010j\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bj\u0010\u0087\u0001\u001a\u0006\bî\u0001\u0010\u0089\u0001R\u001d\u0010k\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bk\u0010\u0087\u0001\u001a\u0006\bï\u0001\u0010\u0089\u0001R\u001f\u0010m\u001a\u0004\u0018\u00010l8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bm\u0010ð\u0001\u001a\u0006\bñ\u0001\u0010ò\u0001R\u001f\u0010o\u001a\u0004\u0018\u00010n8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bo\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001R\u001f\u0010q\u001a\u0004\u0018\u00010p8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bq\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001R\u001f\u0010s\u001a\u0004\u0018\u00010r8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bs\u0010ù\u0001\u001a\u0006\bú\u0001\u0010û\u0001R\u001f\u0010u\u001a\u0004\u0018\u00010t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bu\u0010ü\u0001\u001a\u0006\bý\u0001\u0010þ\u0001R\u001f\u0010w\u001a\u0004\u0018\u00010v8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bw\u0010ÿ\u0001\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002R\u001c\u0010x\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\bx\u0010ª\u0001\u001a\u0005\bx\u0010¬\u0001R\u001d\u0010|\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b|\u0010ª\u0001\u001a\u0006\b\u0082\u0002\u0010¬\u0001R\u001f\u0010~\u001a\u0004\u0018\u00010}8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b~\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002R\"\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0086\u0002\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002R#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0017\u0010\u0089\u0002\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002R#\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00158\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b*\u0010\u0089\u0002\u001a\u0006\b\u008c\u0002\u0010\u008b\u0002R#\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00158\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b5\u0010\u0089\u0002\u001a\u0006\b\u008d\u0002\u0010\u008b\u0002R#\u00106\u001a\b\u0012\u0004\u0012\u00020+0\u00158\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b6\u0010\u0089\u0002\u001a\u0006\b\u008e\u0002\u0010\u008b\u0002R#\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u00158\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bA\u0010\u0089\u0002\u001a\u0006\b\u008f\u0002\u0010\u008b\u0002R#\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u00158\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bC\u0010\u0089\u0002\u001a\u0006\b\u0090\u0002\u0010\u008b\u0002R#\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u00158\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bS\u0010\u0089\u0002\u001a\u0006\b\u0091\u0002\u0010\u008b\u0002R#\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00030\u00158\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bT\u0010\u0089\u0002\u001a\u0006\b\u0092\u0002\u0010\u008b\u0002R#\u0010^\u001a\b\u0012\u0004\u0012\u00020R0\u00158\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b^\u0010\u0089\u0002\u001a\u0006\b\u0093\u0002\u0010\u008b\u0002R#\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00030\u00158\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\by\u0010\u0089\u0002\u001a\u0006\b\u0094\u0002\u0010\u008b\u0002R#\u0010{\u001a\b\u0012\u0004\u0012\u00020z0\u00158\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b{\u0010\u0089\u0002\u001a\u0006\b\u0095\u0002\u0010\u008b\u0002R+\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u007f8\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0096\u0002\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002¨\u0006\u009a\u0002"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "name", "category", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "image_id", "", "in_stock", "is_veg", "", "price", "final_price", "Lcom/swiggy/presentation/food/v2/Variant;", "variants", "Lcom/swiggy/presentation/food/v2/VariantsV2;", "variants_v2", "max_addons", "max_free_addons", "", "Lcom/swiggy/presentation/food/v2/AddonGroup;", "addons", "out_of_stock_message", "next_available_at_message", "Lcom/swiggy/presentation/food/v2/DishAttribute;", "item_attribute", "default_price", "Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "ribbon", "reward_type", "rest_id", "variants_v2_price", "max_quantity", "", "show_image", "type", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "sub_text", "show_ribbon", "Lcom/swiggy/presentation/food/v2/OfferTag;", "offer_tags", "Lcom/swiggy/presentation/food/v2/SpecialCategoryTag;", "item_badge", "quantity", "Lcom/swiggy/sand/badges/v1/BadgesEntityResponse;", "badges_v2", "item_nudge_type", "alt_text", "Lcom/swiggy/presentation/food/v2/DishInfo$Accessibility;", "accessibility", "Lcom/swiggy/presentation/food/v2/ItemInfoTag;", "item_info_tags", "special_category_tags", "is_healthy", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount;", "item_level_discount", "Lcom/swiggy/presentation/food/v2/ImageView;", "image_view", "is_bestseller", "is_guiltfree", "Lcom/swiggy/presentation/food/v2/Ratings;", "ratings", "Lcom/swiggy/presentation/food/v2/CustomisationCategory;", "customisation_categories", "Lcom/swiggy/presentation/food/v2/CreatorContent;", "creator_contents", "Lcom/swiggy/presentation/food/v2/DishPersonalizedMarker;", "dish_personalized_marker", "pre_added_quantity", "Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;", "item_cart_category_type", "is_kidcategory", "item_price_strike_off", "Lcom/swiggy/presentation/food/v2/Eatlists;", "eatlists", "out_of_stock_image_id", "cart_context", "image_overlay_text", "is_bolt", "bolt_image_id", "Lcom/swiggy/presentation/food/v2/ImageBadges;", "image_badges", "offer_ids", "has_static_info", "Lcom/swiggy/presentation/food/v2/StaticDishInfo;", "static_dish_info", "item_offer_cart_meta", "edgecache_dish_id", "Lcom/swiggy/presentation/food/v2/ImageBadges$RelativeSize;", "size", "Lcom/swiggy/presentation/food/v2/ServeSize;", "serve_size", "item_overlay_tags", "is_ninetyninestore_item", "ninetyninestore_image", "parent_id", "Lcom/swiggy/presentation/food/v2/MenuScrollConfig;", "menu_scroll_config", "hide_description", "Lcom/swiggy/presentation/food/v2/DishOfTheDayPresentation;", "dish_of_the_day_presentation", "potential_discounted_price", "Lcom/swiggy/presentation/food/v2/OfferCategory;", "offer_category", "offer_header", "offer_sub_header", "Lcom/swiggy/presentation/food/v2/MastheadPresentation;", "masthead_presentation", "Lcom/swiggy/gandalf/widgets/v2/VideoCardInfo;", "video_info", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "name_v2", "Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;", "description_v2", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "media_dimensions", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "next_category", CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, "menu_filter_ids", "Lcom/swiggy/presentation/food/v2/PositionedWidgetBadgeList;", "widget_badges", "enable_widget_badges", "Lcom/swiggy/presentation/food/v2/PriceComparisonComms;", "price_comparison_comms", "", "instrumentation_meta_map", "Lcom/swiggy/presentation/food/v2/LootMetaInfo;", "loot_meta_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIFFLcom/swiggy/presentation/food/v2/Variant;Lcom/swiggy/presentation/food/v2/VariantsV2;IILjava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/DishAttribute;FLcom/swiggy/gandalf/widgets/v2/Ribbon;Ljava/lang/String;Ljava/lang/String;FIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lcom/swiggy/presentation/food/v2/SpecialCategoryTag;Ljava/lang/String;Lcom/swiggy/sand/badges/v1/BadgesEntityResponse;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/DishInfo$Accessibility;Ljava/util/List;Ljava/util/List;ZLcom/swiggy/presentation/food/v2/ItemLevelDiscount;Lcom/swiggy/presentation/food/v2/ImageView;ZZLcom/swiggy/presentation/food/v2/Ratings;Ljava/util/List;Ljava/util/List;Lcom/swiggy/presentation/food/v2/DishPersonalizedMarker;ILcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;ZZLcom/swiggy/presentation/food/v2/Eatlists;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ZLcom/swiggy/presentation/food/v2/StaticDishInfo;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/ImageBadges$RelativeSize;Lcom/swiggy/presentation/food/v2/ServeSize;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/MenuScrollConfig;ZLcom/swiggy/presentation/food/v2/DishOfTheDayPresentation;FLcom/swiggy/presentation/food/v2/OfferCategory;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/MastheadPresentation;Lcom/swiggy/gandalf/widgets/v2/VideoCardInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/Footer;ZLjava/util/List;Ljava/util/List;ZLcom/swiggy/presentation/food/v2/PriceComparisonComms;Ljava/util/Map;Lcom/swiggy/presentation/food/v2/LootMetaInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "getCategory", "getDescription", "getImage_id", "I", "getIn_stock", "()I", "F", "getPrice", "()F", "getFinal_price", "Lcom/swiggy/presentation/food/v2/Variant;", "getVariants", "()Lcom/swiggy/presentation/food/v2/Variant;", "Lcom/swiggy/presentation/food/v2/VariantsV2;", "getVariants_v2", "()Lcom/swiggy/presentation/food/v2/VariantsV2;", "getMax_addons", "getMax_free_addons", "getOut_of_stock_message", "getNext_available_at_message", "Lcom/swiggy/presentation/food/v2/DishAttribute;", "getItem_attribute", "()Lcom/swiggy/presentation/food/v2/DishAttribute;", "getDefault_price", "Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "getRibbon", "()Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "getReward_type", "getRest_id", "getVariants_v2_price", "getMax_quantity", "Z", "getShow_image", "()Z", "getType", "getText", "getSub_text", "getShow_ribbon", "Lcom/swiggy/presentation/food/v2/SpecialCategoryTag;", "getItem_badge", "()Lcom/swiggy/presentation/food/v2/SpecialCategoryTag;", "getQuantity", "Lcom/swiggy/sand/badges/v1/BadgesEntityResponse;", "getBadges_v2", "()Lcom/swiggy/sand/badges/v1/BadgesEntityResponse;", "getItem_nudge_type", "getAlt_text", "Lcom/swiggy/presentation/food/v2/DishInfo$Accessibility;", "getAccessibility", "()Lcom/swiggy/presentation/food/v2/DishInfo$Accessibility;", "Lcom/swiggy/presentation/food/v2/ItemLevelDiscount;", "getItem_level_discount", "()Lcom/swiggy/presentation/food/v2/ItemLevelDiscount;", "Lcom/swiggy/presentation/food/v2/ImageView;", "getImage_view", "()Lcom/swiggy/presentation/food/v2/ImageView;", "Lcom/swiggy/presentation/food/v2/Ratings;", "getRatings", "()Lcom/swiggy/presentation/food/v2/Ratings;", "Lcom/swiggy/presentation/food/v2/DishPersonalizedMarker;", "getDish_personalized_marker", "()Lcom/swiggy/presentation/food/v2/DishPersonalizedMarker;", "getPre_added_quantity", "Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;", "getItem_cart_category_type", "()Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;", "getItem_price_strike_off", "Lcom/swiggy/presentation/food/v2/Eatlists;", "getEatlists", "()Lcom/swiggy/presentation/food/v2/Eatlists;", "getOut_of_stock_image_id", "getCart_context", "getImage_overlay_text", "getBolt_image_id", "getHas_static_info", "Lcom/swiggy/presentation/food/v2/StaticDishInfo;", "getStatic_dish_info", "()Lcom/swiggy/presentation/food/v2/StaticDishInfo;", "getItem_offer_cart_meta", "getEdgecache_dish_id", "Lcom/swiggy/presentation/food/v2/ImageBadges$RelativeSize;", "getSize", "()Lcom/swiggy/presentation/food/v2/ImageBadges$RelativeSize;", "Lcom/swiggy/presentation/food/v2/ServeSize;", "getServe_size", "()Lcom/swiggy/presentation/food/v2/ServeSize;", "getNinetyninestore_image", "getParent_id", "Lcom/swiggy/presentation/food/v2/MenuScrollConfig;", "getMenu_scroll_config", "()Lcom/swiggy/presentation/food/v2/MenuScrollConfig;", "getHide_description", "Lcom/swiggy/presentation/food/v2/DishOfTheDayPresentation;", "getDish_of_the_day_presentation", "()Lcom/swiggy/presentation/food/v2/DishOfTheDayPresentation;", "getPotential_discounted_price", "Lcom/swiggy/presentation/food/v2/OfferCategory;", "getOffer_category", "()Lcom/swiggy/presentation/food/v2/OfferCategory;", "getOffer_header", "getOffer_sub_header", "Lcom/swiggy/presentation/food/v2/MastheadPresentation;", "getMasthead_presentation", "()Lcom/swiggy/presentation/food/v2/MastheadPresentation;", "Lcom/swiggy/gandalf/widgets/v2/VideoCardInfo;", "getVideo_info", "()Lcom/swiggy/gandalf/widgets/v2/VideoCardInfo;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getName_v2", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;", "getDescription_v2", "()Lcom/swiggy/gandalf/widgets/v2/TextWithLimiter;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getMedia_dimensions", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "getNext_category", "()Lcom/swiggy/gandalf/widgets/v2/Footer;", "getEnable_widget_badges", "Lcom/swiggy/presentation/food/v2/PriceComparisonComms;", "getPrice_comparison_comms", "()Lcom/swiggy/presentation/food/v2/PriceComparisonComms;", "Lcom/swiggy/presentation/food/v2/LootMetaInfo;", "getLoot_meta_info", "()Lcom/swiggy/presentation/food/v2/LootMetaInfo;", "Ljava/util/List;", "getAddons", "()Ljava/util/List;", "getOffer_tags", "getItem_info_tags", "getSpecial_category_tags", "getCustomisation_categories", "getCreator_contents", "getImage_badges", "getOffer_ids", "getItem_overlay_tags", "getMenu_filter_ids", "getWidget_badges", "Ljava/util/Map;", "getInstrumentation_meta_map", "()Ljava/util/Map;", "Accessibility", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DishInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DishInfo> ADAPTER = new g3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DishInfo.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishInfo$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 34, tag = InputImage.IMAGE_FORMAT_YUV_420_888)
    private final Accessibility accessibility;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AddonGroup#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 13, tag = 14)
    @NotNull
    private final List<AddonGroup> addons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 33, tag = 34)
    @NotNull
    private final String alt_text;

    @WireField(adapter = "com.swiggy.sand.badges.v1.BadgesEntityResponse#ADAPTER", jsonName = "badgesV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 31, tag = 32)
    private final BadgesEntityResponse badges_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "boltImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 55, tag = 56)
    @NotNull
    private final String bolt_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "cartContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 52, tag = 53)
    @NotNull
    private final String cart_context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String category;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CreatorContent#ADAPTER", jsonName = "creatorContents", label = WireField.Label.REPEATED, schemaIndex = 44, tag = 45)
    @NotNull
    private final List<CreatorContent> creator_contents;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CustomisationCategory#ADAPTER", jsonName = "customisationCategories", label = WireField.Label.REPEATED, schemaIndex = 43, tag = 44)
    @NotNull
    private final List<CustomisationCategory> customisation_categories;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "defaultPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final float default_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextWithLimiter#ADAPTER", jsonName = "descriptionV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 78, tag = 79)
    private final TextWithLimiter description_v2;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishOfTheDayPresentation#ADAPTER", jsonName = "dishOfTheDayPresentation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = JPAKEParticipant.STATE_ROUND_3_VALIDATED, tag = 71)
    private final DishOfTheDayPresentation dish_of_the_day_presentation;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishPersonalizedMarker#ADAPTER", jsonName = "dishPersonalizedMarker", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 45, tag = 46)
    private final DishPersonalizedMarker dish_personalized_marker;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Eatlists#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 50, tag = 51)
    private final Eatlists eatlists;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "edgecacheDishId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 61, tag = 62)
    @NotNull
    private final String edgecache_dish_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "enableWidgetBadges", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 84, tag = 85)
    private final boolean enable_widget_badges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "finalPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final float final_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasStaticInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 58, tag = 59)
    private final boolean has_static_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 69, tag = JPAKEParticipant.STATE_ROUND_3_VALIDATED)
    private final boolean hide_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ImageBadges#ADAPTER", jsonName = "imageBadges", label = WireField.Label.REPEATED, schemaIndex = 56, tag = 57)
    @NotNull
    private final List<ImageBadges> image_badges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageOverlayText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 53, tag = 54)
    @NotNull
    private final String image_overlay_text;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ImageView#ADAPTER", jsonName = "imageView", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 39, tag = 40)
    @NotNull
    private final ImageView image_view;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "inStock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int in_stock;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "instrumentationMetaMap", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 86, tag = 87)
    @NotNull
    private final Map<String, String> instrumentation_meta_map;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isBestseller", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 40, tag = RequestError.NO_DEV_KEY)
    private final boolean is_bestseller;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isBolt", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 54, tag = 55)
    private final boolean is_bolt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isGuiltfree", label = WireField.Label.OMIT_IDENTITY, schemaIndex = RequestError.NO_DEV_KEY, tag = 42)
    private final boolean is_guiltfree;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isHealthy", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 37, tag = 38)
    private final boolean is_healthy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isKidcategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = SkeinParameters.PARAM_TYPE_MESSAGE, tag = 49)
    private final boolean is_kidcategory;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isNinetyninestoreItem", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 65, tag = 66)
    private final boolean is_ninetyninestore_item;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isPromoted", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 81, tag = 82)
    private final boolean is_promoted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isVeg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int is_veg;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishAttribute#ADAPTER", jsonName = "itemAttribute", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final DishAttribute item_attribute;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SpecialCategoryTag#ADAPTER", jsonName = "itemBadge", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 30)
    private final SpecialCategoryTag item_badge;

    @WireField(adapter = "com.swiggy.cms.catalogintelligence.entityattributes.v1.ItemCartCategoryType#ADAPTER", jsonName = "itemCartCategoryType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 47, tag = SkeinParameters.PARAM_TYPE_MESSAGE)
    @NotNull
    private final ItemCartCategoryType item_cart_category_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemInfoTag#ADAPTER", jsonName = "itemInfoTags", label = WireField.Label.REPEATED, schemaIndex = InputImage.IMAGE_FORMAT_YUV_420_888, tag = 36)
    @NotNull
    private final List<ItemInfoTag> item_info_tags;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemLevelDiscount#ADAPTER", jsonName = "itemLevelDiscount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 38, tag = 39)
    @NotNull
    private final ItemLevelDiscount item_level_discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemNudgeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 32, tag = 33)
    @NotNull
    private final String item_nudge_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemOfferCartMeta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = JPAKEParticipant.STATE_ROUND_3_CREATED, tag = 61)
    @NotNull
    private final String item_offer_cart_meta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ImageBadges#ADAPTER", jsonName = "itemOverlayTags", label = WireField.Label.REPEATED, schemaIndex = 64, tag = 65)
    @NotNull
    private final List<ImageBadges> item_overlay_tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "itemPriceStrikeOff", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 49, tag = 50)
    private final boolean item_price_strike_off;

    @WireField(adapter = "com.swiggy.presentation.food.v2.LootMetaInfo#ADAPTER", jsonName = "lootMetaInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 87, tag = 88)
    private final LootMetaInfo loot_meta_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MastheadPresentation#ADAPTER", jsonName = "mastheadPresentation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 75, tag = 76)
    private final MastheadPresentation masthead_presentation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxAddons", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final int max_addons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxFreeAddons", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final int max_free_addons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    private final int max_quantity;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "mediaDimensions", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 79, tag = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION)
    private final ImageInfoLayoutCard.ItemStyle media_dimensions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "menuFilterIds", label = WireField.Label.REPEATED, schemaIndex = 82, tag = 83)
    @NotNull
    private final List<String> menu_filter_ids;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MenuScrollConfig#ADAPTER", jsonName = "menuScrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 68, tag = 69)
    private final MenuScrollConfig menu_scroll_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "nameV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 77, tag = 78)
    private final TextInfo name_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nextAvailableAtMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String next_available_at_message;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Footer#ADAPTER", jsonName = "nextCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION, tag = 81)
    private final Footer next_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ninetyninestoreImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 66, tag = 67)
    @NotNull
    private final String ninetyninestore_image;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OfferCategory#ADAPTER", jsonName = "offerCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 72, tag = 73)
    @NotNull
    private final OfferCategory offer_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerHeader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 73, tag = 74)
    @NotNull
    private final String offer_header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerIds", label = WireField.Label.REPEATED, schemaIndex = 57, tag = 58)
    @NotNull
    private final List<String> offer_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerSubHeader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 74, tag = 75)
    @NotNull
    private final String offer_sub_header;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OfferTag#ADAPTER", jsonName = "offerTags", label = WireField.Label.REPEATED, schemaIndex = 28, tag = 29)
    @NotNull
    private final List<OfferTag> offer_tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "outOfStockImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 51, tag = 52)
    @NotNull
    private final String out_of_stock_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "outOfStockMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String out_of_stock_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "parentId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 67, tag = 68)
    @NotNull
    private final String parent_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "potentialDiscountedPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 71, tag = 72)
    private final float potential_discounted_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "preAddedQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 46, tag = 47)
    private final int pre_added_quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final float price;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PriceComparisonComms#ADAPTER", jsonName = "priceComparisonComms", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 85, tag = 86)
    private final PriceComparisonComms price_comparison_comms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 30, tag = 31)
    @NotNull
    private final String quantity;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Ratings#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 42, tag = 43)
    private final Ratings ratings;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "restId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final String rest_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rewardType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    @NotNull
    private final String reward_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Ribbon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final Ribbon ribbon;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ServeSize#ADAPTER", jsonName = "serveSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = SkeinParameters.PARAM_TYPE_OUTPUT, tag = 64)
    private final ServeSize serve_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
    private final boolean show_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showRibbon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
    private final boolean show_ribbon;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ImageBadges$RelativeSize#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 62, tag = SkeinParameters.PARAM_TYPE_OUTPUT)
    private final ImageBadges.RelativeSize size;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SpecialCategoryTag#ADAPTER", jsonName = "specialCategoryTags", label = WireField.Label.REPEATED, schemaIndex = 36, tag = 37)
    @NotNull
    private final List<SpecialCategoryTag> special_category_tags;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StaticDishInfo#ADAPTER", jsonName = "staticDishInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 59, tag = JPAKEParticipant.STATE_ROUND_3_CREATED)
    private final StaticDishInfo static_dish_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    @NotNull
    private final String sub_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
    @NotNull
    private final String type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Variant#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Variant variants;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VariantsV2#ADAPTER", jsonName = "variantsV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final VariantsV2 variants_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "variantsV2Price", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    private final float variants_v2_price;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VideoCardInfo#ADAPTER", jsonName = "videoInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 76, tag = 77)
    private final VideoCardInfo video_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PositionedWidgetBadgeList#ADAPTER", jsonName = "widgetBadges", label = WireField.Label.REPEATED, schemaIndex = 83, tag = 84)
    @NotNull
    private final List<PositionedWidgetBadgeList> widget_badges;

    /* JADX WARN: Illegal instructions before constructor call */
    public DishInfo(String str, String str2, String str3, String str4, String str5, int i2, int i3, float f2, float f3, Variant variant, VariantsV2 variantsV2, int i4, int i5, List list, String str6, String str7, DishAttribute dishAttribute, float f4, Ribbon ribbon, String str8, String str9, float f5, int i6, boolean z, String str10, String str11, String str12, boolean z2, List list2, SpecialCategoryTag specialCategoryTag, String str13, BadgesEntityResponse badgesEntityResponse, String str14, String str15, Accessibility accessibility, List list3, List list4, boolean z3, ItemLevelDiscount itemLevelDiscount, ImageView imageView, boolean z4, boolean z5, Ratings ratings, List list5, List list6, DishPersonalizedMarker dishPersonalizedMarker, int i7, ItemCartCategoryType itemCartCategoryType, boolean z6, boolean z7, Eatlists eatlists, String str16, String str17, String str18, boolean z8, String str19, List list7, List list8, boolean z9, StaticDishInfo staticDishInfo, String str20, String str21, ImageBadges.RelativeSize relativeSize, ServeSize serveSize, List list9, boolean z10, String str22, String str23, MenuScrollConfig menuScrollConfig, boolean z11, DishOfTheDayPresentation dishOfTheDayPresentation, float f6, OfferCategory offerCategory, String str24, String str25, MastheadPresentation mastheadPresentation, VideoCardInfo videoCardInfo, TextInfo textInfo, TextWithLimiter textWithLimiter, ImageInfoLayoutCard.ItemStyle itemStyle, Footer footer, boolean z12, List list10, List list11, boolean z13, PriceComparisonComms priceComparisonComms, Map map, LootMetaInfo lootMetaInfo, ByteString byteString, int i8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        String str26 = (i8 & 1) != 0 ? "" : str;
        String str27 = (i8 & 2) != 0 ? "" : str2;
        String str28 = (i8 & 4) != 0 ? "" : str3;
        String str29 = (i8 & 8) != 0 ? "" : str4;
        String str30 = (i8 & 16) != 0 ? "" : str5;
        int i11 = (i8 & 32) != 0 ? 0 : i2;
        int i12 = (i8 & 64) != 0 ? 0 : i3;
        float f7 = (i8 & 128) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2;
        float f8 = (i8 & 256) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f3;
        Variant variant2 = (i8 & 512) != 0 ? null : variant;
        VariantsV2 variantsV3 = (i8 & 1024) != 0 ? null : variantsV2;
        int i13 = (i8 & Barcode.FORMAT_PDF417) != 0 ? 0 : i4;
        String str31 = str26;
        int i14 = (i8 & 4096) != 0 ? 0 : i5;
        List list12 = (i8 & 8192) != 0 ? EmptyList.f87280a : list;
        String str32 = (i8 & 16384) != 0 ? "" : str6;
        String str33 = (i8 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str7;
        DishAttribute dishAttribute2 = (i8 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : dishAttribute;
        float f9 = (i8 & 131072) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f4;
        Ribbon ribbon2 = (i8 & 262144) != 0 ? null : ribbon;
        String str34 = (i8 & 524288) != 0 ? "" : str8;
        String str35 = (i8 & 1048576) != 0 ? "" : str9;
        float f10 = (i8 & 2097152) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f5;
        int i15 = (i8 & 4194304) != 0 ? 0 : i6;
        boolean z14 = (i8 & 8388608) != 0 ? false : z;
        String str36 = (i8 & 16777216) != 0 ? "" : str10;
        String str37 = (i8 & 33554432) != 0 ? "" : str11;
        String str38 = (i8 & 67108864) != 0 ? "" : str12;
        boolean z15 = (i8 & 134217728) != 0 ? false : z2;
        List list13 = (i8 & 268435456) != 0 ? EmptyList.f87280a : list2;
        SpecialCategoryTag specialCategoryTag2 = (i8 & 536870912) != 0 ? null : specialCategoryTag;
        String str39 = (i8 & 1073741824) != 0 ? "" : str13;
        BadgesEntityResponse badgesEntityResponse2 = (i8 & Integer.MIN_VALUE) != 0 ? null : badgesEntityResponse;
        this(str31, str27, str28, str29, str30, i11, i12, f7, f8, variant2, variantsV3, i13, i14, list12, str32, str33, dishAttribute2, f9, ribbon2, str34, str35, f10, i15, z14, str36, str37, str38, z15, list13, specialCategoryTag2, str39, badgesEntityResponse2, (i9 & 1) != 0 ? "" : str14, (i9 & 2) != 0 ? "" : str15, (i9 & 4) != 0 ? null : accessibility, (i9 & 8) != 0 ? EmptyList.f87280a : list3, (i9 & 16) != 0 ? EmptyList.f87280a : list4, (i9 & 32) != 0 ? false : z3, (i9 & 64) != 0 ? ItemLevelDiscount.ITEM_LEVEL_DISCOUNT_INVALID.INSTANCE : itemLevelDiscount, (i9 & 128) != 0 ? ImageView.IMAGE_VIEW_INVALID.INSTANCE : imageView, (i9 & 256) != 0 ? false : z4, (i9 & 512) != 0 ? false : z5, (i9 & 1024) != 0 ? null : ratings, (i9 & Barcode.FORMAT_PDF417) != 0 ? EmptyList.f87280a : list5, (i9 & 4096) != 0 ? EmptyList.f87280a : list6, (i9 & 8192) != 0 ? null : dishPersonalizedMarker, (i9 & 16384) != 0 ? 0 : i7, (i9 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID.INSTANCE : itemCartCategoryType, (i9 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? false : z6, (i9 & 131072) != 0 ? false : z7, (i9 & 262144) != 0 ? null : eatlists, (i9 & 524288) != 0 ? "" : str16, (i9 & 1048576) != 0 ? "" : str17, (i9 & 2097152) != 0 ? "" : str18, (i9 & 4194304) != 0 ? false : z8, (i9 & 8388608) != 0 ? "" : str19, (i9 & 16777216) != 0 ? EmptyList.f87280a : list7, (i9 & 33554432) != 0 ? EmptyList.f87280a : list8, (i9 & 67108864) != 0 ? false : z9, (i9 & 134217728) != 0 ? null : staticDishInfo, (i9 & 268435456) != 0 ? "" : str20, (i9 & 536870912) != 0 ? "" : str21, (i9 & 1073741824) != 0 ? null : relativeSize, (i9 & Integer.MIN_VALUE) != 0 ? null : serveSize, (i10 & 1) != 0 ? EmptyList.f87280a : list9, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? "" : str22, (i10 & 8) != 0 ? "" : str23, (i10 & 16) != 0 ? null : menuScrollConfig, (i10 & 32) != 0 ? false : z11, (i10 & 64) != 0 ? null : dishOfTheDayPresentation, (i10 & 128) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f6, (i10 & 256) != 0 ? OfferCategory.OFFER_CATEGORY_INVALID.INSTANCE : offerCategory, (i10 & 512) != 0 ? "" : str24, (i10 & 1024) == 0 ? str25 : "", (i10 & Barcode.FORMAT_PDF417) != 0 ? null : mastheadPresentation, (i10 & 4096) != 0 ? null : videoCardInfo, (i10 & 8192) != 0 ? null : textInfo, (i10 & 16384) != 0 ? null : textWithLimiter, (i10 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : itemStyle, (i10 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : footer, (i10 & 131072) != 0 ? false : z12, (i10 & 262144) != 0 ? EmptyList.f87280a : list10, (i10 & 524288) != 0 ? EmptyList.f87280a : list11, (i10 & 1048576) != 0 ? false : z13, (i10 & 2097152) != 0 ? null : priceComparisonComms, (i10 & 4194304) != 0 ? kotlin.collections.p0.c() : map, (i10 & 8388608) == 0 ? lootMetaInfo : null, (i10 & 16777216) != 0 ? ByteString.f88811d : byteString);
    }

    public static DishInfo a(DishInfo dishInfo, Variant variant, VariantsV2 variantsV2, List list, DishAttribute dishAttribute, Ribbon ribbon, List list2, SpecialCategoryTag specialCategoryTag, BadgesEntityResponse badgesEntityResponse, Accessibility accessibility, List list3, List list4, Ratings ratings, List list5, List list6, DishPersonalizedMarker dishPersonalizedMarker, Eatlists eatlists, List list7, StaticDishInfo staticDishInfo, ImageBadges.RelativeSize relativeSize, ServeSize serveSize, List list8, MenuScrollConfig menuScrollConfig, DishOfTheDayPresentation dishOfTheDayPresentation, MastheadPresentation mastheadPresentation, VideoCardInfo videoCardInfo, TextInfo textInfo, TextWithLimiter textWithLimiter, ImageInfoLayoutCard.ItemStyle itemStyle, Footer footer, List list9, PriceComparisonComms priceComparisonComms, LootMetaInfo lootMetaInfo, ByteString byteString) {
        String str = dishInfo.id;
        String str2 = dishInfo.name;
        String str3 = dishInfo.category;
        String str4 = dishInfo.description;
        String str5 = dishInfo.image_id;
        int i2 = dishInfo.in_stock;
        int i3 = dishInfo.is_veg;
        float f2 = dishInfo.price;
        float f3 = dishInfo.final_price;
        int i4 = dishInfo.max_addons;
        int i5 = dishInfo.max_free_addons;
        String str6 = dishInfo.out_of_stock_message;
        String str7 = dishInfo.next_available_at_message;
        float f4 = dishInfo.default_price;
        String str8 = dishInfo.reward_type;
        String str9 = dishInfo.rest_id;
        float f5 = dishInfo.variants_v2_price;
        int i6 = dishInfo.max_quantity;
        boolean z = dishInfo.show_image;
        String str10 = dishInfo.type;
        String str11 = dishInfo.text;
        String str12 = dishInfo.sub_text;
        boolean z2 = dishInfo.show_ribbon;
        String str13 = dishInfo.quantity;
        String str14 = dishInfo.item_nudge_type;
        String str15 = dishInfo.alt_text;
        boolean z3 = dishInfo.is_healthy;
        ItemLevelDiscount itemLevelDiscount = dishInfo.item_level_discount;
        ImageView imageView = dishInfo.image_view;
        boolean z4 = dishInfo.is_bestseller;
        boolean z5 = dishInfo.is_guiltfree;
        int i7 = dishInfo.pre_added_quantity;
        ItemCartCategoryType itemCartCategoryType = dishInfo.item_cart_category_type;
        boolean z6 = dishInfo.is_kidcategory;
        boolean z7 = dishInfo.item_price_strike_off;
        String str16 = dishInfo.out_of_stock_image_id;
        String str17 = dishInfo.cart_context;
        String str18 = dishInfo.image_overlay_text;
        boolean z8 = dishInfo.is_bolt;
        String str19 = dishInfo.bolt_image_id;
        List<String> list10 = dishInfo.offer_ids;
        boolean z9 = dishInfo.has_static_info;
        String str20 = dishInfo.item_offer_cart_meta;
        String str21 = dishInfo.edgecache_dish_id;
        boolean z10 = dishInfo.is_ninetyninestore_item;
        String str22 = dishInfo.ninetyninestore_image;
        String str23 = dishInfo.parent_id;
        boolean z11 = dishInfo.hide_description;
        float f6 = dishInfo.potential_discounted_price;
        OfferCategory offerCategory = dishInfo.offer_category;
        String str24 = dishInfo.offer_header;
        String str25 = dishInfo.offer_sub_header;
        boolean z12 = dishInfo.is_promoted;
        List<String> list11 = dishInfo.menu_filter_ids;
        boolean z13 = dishInfo.enable_widget_badges;
        Map<String, String> map = dishInfo.instrumentation_meta_map;
        dishInfo.getClass();
        return new DishInfo(str, str2, str3, str4, str5, i2, i3, f2, f3, variant, variantsV2, i4, i5, list, str6, str7, dishAttribute, f4, ribbon, str8, str9, f5, i6, z, str10, str11, str12, z2, list2, specialCategoryTag, str13, badgesEntityResponse, str14, str15, accessibility, list3, list4, z3, itemLevelDiscount, imageView, z4, z5, ratings, list5, list6, dishPersonalizedMarker, i7, itemCartCategoryType, z6, z7, eatlists, str16, str17, str18, z8, str19, list7, list10, z9, staticDishInfo, str20, str21, relativeSize, serveSize, list8, z10, str22, str23, menuScrollConfig, z11, dishOfTheDayPresentation, f6, offerCategory, str24, str25, mastheadPresentation, videoCardInfo, textInfo, textWithLimiter, itemStyle, footer, z12, list11, list9, z13, priceComparisonComms, map, lootMetaInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DishInfo)) {
            return false;
        }
        DishInfo dishInfo = (DishInfo) obj;
        return Intrinsics.e(unknownFields(), dishInfo.unknownFields()) && Intrinsics.e(this.id, dishInfo.id) && Intrinsics.e(this.name, dishInfo.name) && Intrinsics.e(this.category, dishInfo.category) && Intrinsics.e(this.description, dishInfo.description) && Intrinsics.e(this.image_id, dishInfo.image_id) && this.in_stock == dishInfo.in_stock && this.is_veg == dishInfo.is_veg && this.price == dishInfo.price && this.final_price == dishInfo.final_price && Intrinsics.e(this.variants, dishInfo.variants) && Intrinsics.e(this.variants_v2, dishInfo.variants_v2) && this.max_addons == dishInfo.max_addons && this.max_free_addons == dishInfo.max_free_addons && Intrinsics.e(this.addons, dishInfo.addons) && Intrinsics.e(this.out_of_stock_message, dishInfo.out_of_stock_message) && Intrinsics.e(this.next_available_at_message, dishInfo.next_available_at_message) && Intrinsics.e(this.item_attribute, dishInfo.item_attribute) && this.default_price == dishInfo.default_price && Intrinsics.e(this.ribbon, dishInfo.ribbon) && Intrinsics.e(this.reward_type, dishInfo.reward_type) && Intrinsics.e(this.rest_id, dishInfo.rest_id) && this.variants_v2_price == dishInfo.variants_v2_price && this.max_quantity == dishInfo.max_quantity && this.show_image == dishInfo.show_image && Intrinsics.e(this.type, dishInfo.type) && Intrinsics.e(this.text, dishInfo.text) && Intrinsics.e(this.sub_text, dishInfo.sub_text) && this.show_ribbon == dishInfo.show_ribbon && Intrinsics.e(this.offer_tags, dishInfo.offer_tags) && Intrinsics.e(this.item_badge, dishInfo.item_badge) && Intrinsics.e(this.quantity, dishInfo.quantity) && Intrinsics.e(this.badges_v2, dishInfo.badges_v2) && Intrinsics.e(this.item_nudge_type, dishInfo.item_nudge_type) && Intrinsics.e(this.alt_text, dishInfo.alt_text) && Intrinsics.e(this.accessibility, dishInfo.accessibility) && Intrinsics.e(this.item_info_tags, dishInfo.item_info_tags) && Intrinsics.e(this.special_category_tags, dishInfo.special_category_tags) && this.is_healthy == dishInfo.is_healthy && Intrinsics.e(this.item_level_discount, dishInfo.item_level_discount) && Intrinsics.e(this.image_view, dishInfo.image_view) && this.is_bestseller == dishInfo.is_bestseller && this.is_guiltfree == dishInfo.is_guiltfree && Intrinsics.e(this.ratings, dishInfo.ratings) && Intrinsics.e(this.customisation_categories, dishInfo.customisation_categories) && Intrinsics.e(this.creator_contents, dishInfo.creator_contents) && Intrinsics.e(this.dish_personalized_marker, dishInfo.dish_personalized_marker) && this.pre_added_quantity == dishInfo.pre_added_quantity && Intrinsics.e(this.item_cart_category_type, dishInfo.item_cart_category_type) && this.is_kidcategory == dishInfo.is_kidcategory && this.item_price_strike_off == dishInfo.item_price_strike_off && Intrinsics.e(this.eatlists, dishInfo.eatlists) && Intrinsics.e(this.out_of_stock_image_id, dishInfo.out_of_stock_image_id) && Intrinsics.e(this.cart_context, dishInfo.cart_context) && Intrinsics.e(this.image_overlay_text, dishInfo.image_overlay_text) && this.is_bolt == dishInfo.is_bolt && Intrinsics.e(this.bolt_image_id, dishInfo.bolt_image_id) && Intrinsics.e(this.image_badges, dishInfo.image_badges) && Intrinsics.e(this.offer_ids, dishInfo.offer_ids) && this.has_static_info == dishInfo.has_static_info && Intrinsics.e(this.static_dish_info, dishInfo.static_dish_info) && Intrinsics.e(this.item_offer_cart_meta, dishInfo.item_offer_cart_meta) && Intrinsics.e(this.edgecache_dish_id, dishInfo.edgecache_dish_id) && Intrinsics.e(this.size, dishInfo.size) && Intrinsics.e(this.serve_size, dishInfo.serve_size) && Intrinsics.e(this.item_overlay_tags, dishInfo.item_overlay_tags) && this.is_ninetyninestore_item == dishInfo.is_ninetyninestore_item && Intrinsics.e(this.ninetyninestore_image, dishInfo.ninetyninestore_image) && Intrinsics.e(this.parent_id, dishInfo.parent_id) && Intrinsics.e(this.menu_scroll_config, dishInfo.menu_scroll_config) && this.hide_description == dishInfo.hide_description && Intrinsics.e(this.dish_of_the_day_presentation, dishInfo.dish_of_the_day_presentation) && this.potential_discounted_price == dishInfo.potential_discounted_price && Intrinsics.e(this.offer_category, dishInfo.offer_category) && Intrinsics.e(this.offer_header, dishInfo.offer_header) && Intrinsics.e(this.offer_sub_header, dishInfo.offer_sub_header) && Intrinsics.e(this.masthead_presentation, dishInfo.masthead_presentation) && Intrinsics.e(this.video_info, dishInfo.video_info) && Intrinsics.e(this.name_v2, dishInfo.name_v2) && Intrinsics.e(this.description_v2, dishInfo.description_v2) && Intrinsics.e(this.media_dimensions, dishInfo.media_dimensions) && Intrinsics.e(this.next_category, dishInfo.next_category) && this.is_promoted == dishInfo.is_promoted && Intrinsics.e(this.menu_filter_ids, dishInfo.menu_filter_ids) && Intrinsics.e(this.widget_badges, dishInfo.widget_badges) && this.enable_widget_badges == dishInfo.enable_widget_badges && Intrinsics.e(this.price_comparison_comms, dishInfo.price_comparison_comms) && Intrinsics.e(this.instrumentation_meta_map, dishInfo.instrumentation_meta_map) && Intrinsics.e(this.loot_meta_info, dishInfo.loot_meta_info);
    }

    public final Accessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final List<AddonGroup> getAddons() {
        return this.addons;
    }

    @NotNull
    public final String getAlt_text() {
        return this.alt_text;
    }

    public final BadgesEntityResponse getBadges_v2() {
        return this.badges_v2;
    }

    @NotNull
    public final String getBolt_image_id() {
        return this.bolt_image_id;
    }

    @NotNull
    public final String getCart_context() {
        return this.cart_context;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final List<CreatorContent> getCreator_contents() {
        return this.creator_contents;
    }

    @NotNull
    public final List<CustomisationCategory> getCustomisation_categories() {
        return this.customisation_categories;
    }

    public final float getDefault_price() {
        return this.default_price;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final TextWithLimiter getDescription_v2() {
        return this.description_v2;
    }

    public final DishOfTheDayPresentation getDish_of_the_day_presentation() {
        return this.dish_of_the_day_presentation;
    }

    public final DishPersonalizedMarker getDish_personalized_marker() {
        return this.dish_personalized_marker;
    }

    public final Eatlists getEatlists() {
        return this.eatlists;
    }

    @NotNull
    public final String getEdgecache_dish_id() {
        return this.edgecache_dish_id;
    }

    public final boolean getEnable_widget_badges() {
        return this.enable_widget_badges;
    }

    public final float getFinal_price() {
        return this.final_price;
    }

    public final boolean getHas_static_info() {
        return this.has_static_info;
    }

    public final boolean getHide_description() {
        return this.hide_description;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<ImageBadges> getImage_badges() {
        return this.image_badges;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final String getImage_overlay_text() {
        return this.image_overlay_text;
    }

    @NotNull
    public final ImageView getImage_view() {
        return this.image_view;
    }

    public final int getIn_stock() {
        return this.in_stock;
    }

    @NotNull
    public final Map<String, String> getInstrumentation_meta_map() {
        return this.instrumentation_meta_map;
    }

    public final DishAttribute getItem_attribute() {
        return this.item_attribute;
    }

    public final SpecialCategoryTag getItem_badge() {
        return this.item_badge;
    }

    @NotNull
    public final ItemCartCategoryType getItem_cart_category_type() {
        return this.item_cart_category_type;
    }

    @NotNull
    public final List<ItemInfoTag> getItem_info_tags() {
        return this.item_info_tags;
    }

    @NotNull
    public final ItemLevelDiscount getItem_level_discount() {
        return this.item_level_discount;
    }

    @NotNull
    public final String getItem_nudge_type() {
        return this.item_nudge_type;
    }

    @NotNull
    public final String getItem_offer_cart_meta() {
        return this.item_offer_cart_meta;
    }

    @NotNull
    public final List<ImageBadges> getItem_overlay_tags() {
        return this.item_overlay_tags;
    }

    public final boolean getItem_price_strike_off() {
        return this.item_price_strike_off;
    }

    public final LootMetaInfo getLoot_meta_info() {
        return this.loot_meta_info;
    }

    public final MastheadPresentation getMasthead_presentation() {
        return this.masthead_presentation;
    }

    public final int getMax_addons() {
        return this.max_addons;
    }

    public final int getMax_free_addons() {
        return this.max_free_addons;
    }

    public final int getMax_quantity() {
        return this.max_quantity;
    }

    public final ImageInfoLayoutCard.ItemStyle getMedia_dimensions() {
        return this.media_dimensions;
    }

    @NotNull
    public final List<String> getMenu_filter_ids() {
        return this.menu_filter_ids;
    }

    public final MenuScrollConfig getMenu_scroll_config() {
        return this.menu_scroll_config;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final TextInfo getName_v2() {
        return this.name_v2;
    }

    @NotNull
    public final String getNext_available_at_message() {
        return this.next_available_at_message;
    }

    public final Footer getNext_category() {
        return this.next_category;
    }

    @NotNull
    public final String getNinetyninestore_image() {
        return this.ninetyninestore_image;
    }

    @NotNull
    public final OfferCategory getOffer_category() {
        return this.offer_category;
    }

    @NotNull
    public final String getOffer_header() {
        return this.offer_header;
    }

    @NotNull
    public final List<String> getOffer_ids() {
        return this.offer_ids;
    }

    @NotNull
    public final String getOffer_sub_header() {
        return this.offer_sub_header;
    }

    @NotNull
    public final List<OfferTag> getOffer_tags() {
        return this.offer_tags;
    }

    @NotNull
    public final String getOut_of_stock_image_id() {
        return this.out_of_stock_image_id;
    }

    @NotNull
    public final String getOut_of_stock_message() {
        return this.out_of_stock_message;
    }

    @NotNull
    public final String getParent_id() {
        return this.parent_id;
    }

    public final float getPotential_discounted_price() {
        return this.potential_discounted_price;
    }

    public final int getPre_added_quantity() {
        return this.pre_added_quantity;
    }

    public final float getPrice() {
        return this.price;
    }

    public final PriceComparisonComms getPrice_comparison_comms() {
        return this.price_comparison_comms;
    }

    @NotNull
    public final String getQuantity() {
        return this.quantity;
    }

    public final Ratings getRatings() {
        return this.ratings;
    }

    @NotNull
    public final String getRest_id() {
        return this.rest_id;
    }

    @NotNull
    public final String getReward_type() {
        return this.reward_type;
    }

    public final Ribbon getRibbon() {
        return this.ribbon;
    }

    public final ServeSize getServe_size() {
        return this.serve_size;
    }

    public final boolean getShow_image() {
        return this.show_image;
    }

    public final boolean getShow_ribbon() {
        return this.show_ribbon;
    }

    public final ImageBadges.RelativeSize getSize() {
        return this.size;
    }

    @NotNull
    public final List<SpecialCategoryTag> getSpecial_category_tags() {
        return this.special_category_tags;
    }

    public final StaticDishInfo getStatic_dish_info() {
        return this.static_dish_info;
    }

    @NotNull
    public final String getSub_text() {
        return this.sub_text;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final Variant getVariants() {
        return this.variants;
    }

    public final VariantsV2 getVariants_v2() {
        return this.variants_v2;
    }

    public final float getVariants_v2_price() {
        return this.variants_v2_price;
    }

    public final VideoCardInfo getVideo_info() {
        return this.video_info;
    }

    @NotNull
    public final List<PositionedWidgetBadgeList> getWidget_badges() {
        return this.widget_badges;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = androidx.appcompat.widget.a1.c(this.final_price, androidx.appcompat.widget.a1.c(this.price, androidx.camera.camera2.internal.l.b(this.is_veg, androidx.camera.camera2.internal.l.b(this.in_stock, defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name), 37, this.category), 37, this.description), 37, this.image_id), 37), 37), 37), 37);
        Variant variant = this.variants;
        int iHashCode = (iC + (variant != null ? variant.hashCode() : 0)) * 37;
        VariantsV2 variantsV2 = this.variants_v2;
        int iB = defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.max_free_addons, androidx.camera.camera2.internal.l.b(this.max_addons, (iHashCode + (variantsV2 != null ? variantsV2.hashCode() : 0)) * 37, 37), 37), 37, this.addons), 37, this.out_of_stock_message), 37, this.next_available_at_message);
        DishAttribute dishAttribute = this.item_attribute;
        int iC2 = androidx.appcompat.widget.a1.c(this.default_price, (iB + (dishAttribute != null ? dishAttribute.hashCode() : 0)) * 37, 37);
        Ribbon ribbon = this.ribbon;
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.max_quantity, androidx.appcompat.widget.a1.c(this.variants_v2_price, defpackage.w.b(defpackage.w.b((iC2 + (ribbon != null ? ribbon.hashCode() : 0)) * 37, 37, this.reward_type), 37, this.rest_id), 37), 37), 37, this.show_image), 37, this.type), 37, this.text), 37, this.sub_text), 37, this.show_ribbon), 37, this.offer_tags);
        SpecialCategoryTag specialCategoryTag = this.item_badge;
        int iB2 = defpackage.w.b((iD + (specialCategoryTag != null ? specialCategoryTag.hashCode() : 0)) * 37, 37, this.quantity);
        BadgesEntityResponse badgesEntityResponse = this.badges_v2;
        int iB3 = defpackage.w.b(defpackage.w.b((iB2 + (badgesEntityResponse != null ? badgesEntityResponse.hashCode() : 0)) * 37, 37, this.item_nudge_type), 37, this.alt_text);
        Accessibility accessibility = this.accessibility;
        int iC3 = defpackage.w.c(defpackage.w.c((this.image_view.hashCode() + ((this.item_level_discount.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iB3 + (accessibility != null ? accessibility.hashCode() : 0)) * 37, 37, this.item_info_tags), 37, this.special_category_tags), 37, this.is_healthy)) * 37)) * 37, 37, this.is_bestseller), 37, this.is_guiltfree);
        Ratings ratings = this.ratings;
        int iD2 = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iC3 + (ratings != null ? ratings.hashCode() : 0)) * 37, 37, this.customisation_categories), 37, this.creator_contents);
        DishPersonalizedMarker dishPersonalizedMarker = this.dish_personalized_marker;
        int iC4 = defpackage.w.c(defpackage.w.c((this.item_cart_category_type.hashCode() + androidx.camera.camera2.internal.l.b(this.pre_added_quantity, (iD2 + (dishPersonalizedMarker != null ? dishPersonalizedMarker.hashCode() : 0)) * 37, 37)) * 37, 37, this.is_kidcategory), 37, this.item_price_strike_off);
        Eatlists eatlists = this.eatlists;
        int iC5 = defpackage.w.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b((iC4 + (eatlists != null ? eatlists.hashCode() : 0)) * 37, 37, this.out_of_stock_image_id), 37, this.cart_context), 37, this.image_overlay_text), 37, this.is_bolt), 37, this.bolt_image_id), 37, this.image_badges), 37, this.offer_ids), 37, this.has_static_info);
        StaticDishInfo staticDishInfo = this.static_dish_info;
        int iB4 = defpackage.w.b(defpackage.w.b((iC5 + (staticDishInfo != null ? staticDishInfo.hashCode() : 0)) * 37, 37, this.item_offer_cart_meta), 37, this.edgecache_dish_id);
        ImageBadges.RelativeSize relativeSize = this.size;
        int iHashCode2 = (iB4 + (relativeSize != null ? relativeSize.hashCode() : 0)) * 37;
        ServeSize serveSize = this.serve_size;
        int iB5 = defpackage.w.b(defpackage.w.b(defpackage.w.c(androidx.camera.camera2.internal.l.d((iHashCode2 + (serveSize != null ? serveSize.hashCode() : 0)) * 37, 37, this.item_overlay_tags), 37, this.is_ninetyninestore_item), 37, this.ninetyninestore_image), 37, this.parent_id);
        MenuScrollConfig menuScrollConfig = this.menu_scroll_config;
        int iC6 = defpackage.w.c((iB5 + (menuScrollConfig != null ? menuScrollConfig.hashCode() : 0)) * 37, 37, this.hide_description);
        DishOfTheDayPresentation dishOfTheDayPresentation = this.dish_of_the_day_presentation;
        int iB6 = defpackage.w.b(defpackage.w.b((this.offer_category.hashCode() + androidx.appcompat.widget.a1.c(this.potential_discounted_price, (iC6 + (dishOfTheDayPresentation != null ? dishOfTheDayPresentation.hashCode() : 0)) * 37, 37)) * 37, 37, this.offer_header), 37, this.offer_sub_header);
        MastheadPresentation mastheadPresentation = this.masthead_presentation;
        int iHashCode3 = (iB6 + (mastheadPresentation != null ? mastheadPresentation.hashCode() : 0)) * 37;
        VideoCardInfo videoCardInfo = this.video_info;
        int iHashCode4 = (iHashCode3 + (videoCardInfo != null ? videoCardInfo.hashCode() : 0)) * 37;
        TextInfo textInfo = this.name_v2;
        int iHashCode5 = (iHashCode4 + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextWithLimiter textWithLimiter = this.description_v2;
        int iHashCode6 = (iHashCode5 + (textWithLimiter != null ? textWithLimiter.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.ItemStyle itemStyle = this.media_dimensions;
        int iHashCode7 = (iHashCode6 + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
        Footer footer = this.next_category;
        int iC7 = defpackage.w.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.c((iHashCode7 + (footer != null ? footer.hashCode() : 0)) * 37, 37, this.is_promoted), 37, this.menu_filter_ids), 37, this.widget_badges), 37, this.enable_widget_badges);
        PriceComparisonComms priceComparisonComms = this.price_comparison_comms;
        int iD3 = androidx.activity.a.d(this.instrumentation_meta_map, (iC7 + (priceComparisonComms != null ? priceComparisonComms.hashCode() : 0)) * 37, 37);
        LootMetaInfo lootMetaInfo = this.loot_meta_info;
        int iHashCode8 = iD3 + (lootMetaInfo != null ? lootMetaInfo.hashCode() : 0);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    /* JADX INFO: renamed from: is_bestseller, reason: from getter */
    public final boolean getIs_bestseller() {
        return this.is_bestseller;
    }

    /* JADX INFO: renamed from: is_bolt, reason: from getter */
    public final boolean getIs_bolt() {
        return this.is_bolt;
    }

    /* JADX INFO: renamed from: is_guiltfree, reason: from getter */
    public final boolean getIs_guiltfree() {
        return this.is_guiltfree;
    }

    /* JADX INFO: renamed from: is_healthy, reason: from getter */
    public final boolean getIs_healthy() {
        return this.is_healthy;
    }

    /* JADX INFO: renamed from: is_kidcategory, reason: from getter */
    public final boolean getIs_kidcategory() {
        return this.is_kidcategory;
    }

    /* JADX INFO: renamed from: is_ninetyninestore_item, reason: from getter */
    public final boolean getIs_ninetyninestore_item() {
        return this.is_ninetyninestore_item;
    }

    /* JADX INFO: renamed from: is_promoted, reason: from getter */
    public final boolean getIs_promoted() {
        return this.is_promoted;
    }

    /* JADX INFO: renamed from: is_veg, reason: from getter */
    public final int getIs_veg() {
        return this.is_veg;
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
        com.google.android.gms.internal.ads.a.v("category=", Internal.sanitize(this.category), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.appsflyer.internal.k.q(this.in_stock, "in_stock=", arrayList);
        com.appsflyer.internal.k.q(this.is_veg, "is_veg=", arrayList);
        com.google.android.gms.internal.ads.a.p("price=", this.price, arrayList);
        com.google.android.gms.internal.ads.a.p("final_price=", this.final_price, arrayList);
        Variant variant = this.variants;
        if (variant != null) {
            arrayList.add("variants=" + variant);
        }
        VariantsV2 variantsV2 = this.variants_v2;
        if (variantsV2 != null) {
            arrayList.add("variants_v2=" + variantsV2);
        }
        com.appsflyer.internal.k.q(this.max_addons, "max_addons=", arrayList);
        com.appsflyer.internal.k.q(this.max_free_addons, "max_free_addons=", arrayList);
        if (!this.addons.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("addons=", arrayList, this.addons);
        }
        com.google.android.gms.internal.ads.a.v("out_of_stock_message=", Internal.sanitize(this.out_of_stock_message), arrayList);
        com.google.android.gms.internal.ads.a.v("next_available_at_message=", Internal.sanitize(this.next_available_at_message), arrayList);
        DishAttribute dishAttribute = this.item_attribute;
        if (dishAttribute != null) {
            arrayList.add("item_attribute=" + dishAttribute);
        }
        com.google.android.gms.internal.ads.a.p("default_price=", this.default_price, arrayList);
        Ribbon ribbon = this.ribbon;
        if (ribbon != null) {
            arrayList.add("ribbon=" + ribbon);
        }
        com.google.android.gms.internal.ads.a.v("reward_type=", Internal.sanitize(this.reward_type), arrayList);
        com.google.android.gms.internal.ads.a.v("rest_id=", Internal.sanitize(this.rest_id), arrayList);
        com.google.android.gms.internal.ads.a.p("variants_v2_price=", this.variants_v2_price, arrayList);
        com.appsflyer.internal.k.q(this.max_quantity, "max_quantity=", arrayList);
        com.appsflyer.internal.k.y("show_image=", arrayList, this.show_image);
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
        com.appsflyer.internal.k.y("show_ribbon=", arrayList, this.show_ribbon);
        if (!this.offer_tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offer_tags=", arrayList, this.offer_tags);
        }
        SpecialCategoryTag specialCategoryTag = this.item_badge;
        if (specialCategoryTag != null) {
            arrayList.add("item_badge=" + specialCategoryTag);
        }
        com.google.android.gms.internal.ads.a.v("quantity=", Internal.sanitize(this.quantity), arrayList);
        BadgesEntityResponse badgesEntityResponse = this.badges_v2;
        if (badgesEntityResponse != null) {
            arrayList.add("badges_v2=" + badgesEntityResponse);
        }
        com.google.android.gms.internal.ads.a.v("item_nudge_type=", Internal.sanitize(this.item_nudge_type), arrayList);
        com.google.android.gms.internal.ads.a.v("alt_text=", Internal.sanitize(this.alt_text), arrayList);
        Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            arrayList.add("accessibility=" + accessibility);
        }
        if (!this.item_info_tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("item_info_tags=", arrayList, this.item_info_tags);
        }
        if (!this.special_category_tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("special_category_tags=", arrayList, this.special_category_tags);
        }
        com.appsflyer.internal.k.y("is_healthy=", arrayList, this.is_healthy);
        arrayList.add("item_level_discount=" + this.item_level_discount);
        arrayList.add("image_view=" + this.image_view);
        com.appsflyer.internal.k.y("is_bestseller=", arrayList, this.is_bestseller);
        com.appsflyer.internal.k.y("is_guiltfree=", arrayList, this.is_guiltfree);
        Ratings ratings = this.ratings;
        if (ratings != null) {
            arrayList.add("ratings=" + ratings);
        }
        if (!this.customisation_categories.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("customisation_categories=", arrayList, this.customisation_categories);
        }
        if (!this.creator_contents.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("creator_contents=", arrayList, this.creator_contents);
        }
        DishPersonalizedMarker dishPersonalizedMarker = this.dish_personalized_marker;
        if (dishPersonalizedMarker != null) {
            arrayList.add("dish_personalized_marker=" + dishPersonalizedMarker);
        }
        com.appsflyer.internal.k.q(this.pre_added_quantity, "pre_added_quantity=", arrayList);
        arrayList.add("item_cart_category_type=" + this.item_cart_category_type);
        com.appsflyer.internal.k.y("is_kidcategory=", arrayList, this.is_kidcategory);
        com.appsflyer.internal.k.y("item_price_strike_off=", arrayList, this.item_price_strike_off);
        Eatlists eatlists = this.eatlists;
        if (eatlists != null) {
            arrayList.add("eatlists=" + eatlists);
        }
        com.google.android.gms.internal.ads.a.v("out_of_stock_image_id=", Internal.sanitize(this.out_of_stock_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("cart_context=", Internal.sanitize(this.cart_context), arrayList);
        com.google.android.gms.internal.ads.a.v("image_overlay_text=", Internal.sanitize(this.image_overlay_text), arrayList);
        com.appsflyer.internal.k.y("is_bolt=", arrayList, this.is_bolt);
        com.google.android.gms.internal.ads.a.v("bolt_image_id=", Internal.sanitize(this.bolt_image_id), arrayList);
        if (!this.image_badges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("image_badges=", arrayList, this.image_badges);
        }
        if (!this.offer_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("offer_ids=", Internal.sanitize(this.offer_ids), arrayList);
        }
        com.appsflyer.internal.k.y("has_static_info=", arrayList, this.has_static_info);
        StaticDishInfo staticDishInfo = this.static_dish_info;
        if (staticDishInfo != null) {
            arrayList.add("static_dish_info=" + staticDishInfo);
        }
        com.google.android.gms.internal.ads.a.v("item_offer_cart_meta=", Internal.sanitize(this.item_offer_cart_meta), arrayList);
        com.google.android.gms.internal.ads.a.v("edgecache_dish_id=", Internal.sanitize(this.edgecache_dish_id), arrayList);
        ImageBadges.RelativeSize relativeSize = this.size;
        if (relativeSize != null) {
            arrayList.add("size=" + relativeSize);
        }
        ServeSize serveSize = this.serve_size;
        if (serveSize != null) {
            arrayList.add("serve_size=" + serveSize);
        }
        if (!this.item_overlay_tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("item_overlay_tags=", arrayList, this.item_overlay_tags);
        }
        com.appsflyer.internal.k.y("is_ninetyninestore_item=", arrayList, this.is_ninetyninestore_item);
        com.google.android.gms.internal.ads.a.v("ninetyninestore_image=", Internal.sanitize(this.ninetyninestore_image), arrayList);
        com.google.android.gms.internal.ads.a.v("parent_id=", Internal.sanitize(this.parent_id), arrayList);
        MenuScrollConfig menuScrollConfig = this.menu_scroll_config;
        if (menuScrollConfig != null) {
            arrayList.add("menu_scroll_config=" + menuScrollConfig);
        }
        com.appsflyer.internal.k.y("hide_description=", arrayList, this.hide_description);
        DishOfTheDayPresentation dishOfTheDayPresentation = this.dish_of_the_day_presentation;
        if (dishOfTheDayPresentation != null) {
            arrayList.add("dish_of_the_day_presentation=" + dishOfTheDayPresentation);
        }
        com.google.android.gms.internal.ads.a.p("potential_discounted_price=", this.potential_discounted_price, arrayList);
        arrayList.add("offer_category=" + this.offer_category);
        com.google.android.gms.internal.ads.a.v("offer_header=", Internal.sanitize(this.offer_header), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_sub_header=", Internal.sanitize(this.offer_sub_header), arrayList);
        MastheadPresentation mastheadPresentation = this.masthead_presentation;
        if (mastheadPresentation != null) {
            arrayList.add("masthead_presentation=" + mastheadPresentation);
        }
        VideoCardInfo videoCardInfo = this.video_info;
        if (videoCardInfo != null) {
            arrayList.add("video_info=" + videoCardInfo);
        }
        TextInfo textInfo = this.name_v2;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("name_v2=", textInfo, arrayList);
        }
        TextWithLimiter textWithLimiter = this.description_v2;
        if (textWithLimiter != null) {
            arrayList.add("description_v2=" + textWithLimiter);
        }
        ImageInfoLayoutCard.ItemStyle itemStyle = this.media_dimensions;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("media_dimensions=", itemStyle, arrayList);
        }
        Footer footer = this.next_category;
        if (footer != null) {
            arrayList.add("next_category=" + footer);
        }
        com.appsflyer.internal.k.y("is_promoted=", arrayList, this.is_promoted);
        if (!this.menu_filter_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("menu_filter_ids=", Internal.sanitize(this.menu_filter_ids), arrayList);
        }
        if (!this.widget_badges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("widget_badges=", arrayList, this.widget_badges);
        }
        com.appsflyer.internal.k.y("enable_widget_badges=", arrayList, this.enable_widget_badges);
        PriceComparisonComms priceComparisonComms = this.price_comparison_comms;
        if (priceComparisonComms != null) {
            arrayList.add("price_comparison_comms=" + priceComparisonComms);
        }
        if (!this.instrumentation_meta_map.isEmpty()) {
            com.swiggy.assure.v1.x0.A("instrumentation_meta_map=", this.instrumentation_meta_map, arrayList);
        }
        LootMetaInfo lootMetaInfo = this.loot_meta_info;
        if (lootMetaInfo != null) {
            arrayList.add("loot_meta_info=" + lootMetaInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "DishInfo{", "}", null, 56);
    }

    public DishInfo() {
        this(null, null, null, null, null, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 0, 0, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, false, false, null, null, null, null, 0, null, false, false, null, null, null, null, false, null, null, null, false, null, null, null, null, null, null, false, null, null, null, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, -1, -1, 33554431, null);
    }

    public DishInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i2, int i3, float f2, float f3, Variant variant, VariantsV2 variantsV2, int i4, int i5, @NotNull List<AddonGroup> list, @NotNull String str6, @NotNull String str7, DishAttribute dishAttribute, float f4, Ribbon ribbon, @NotNull String str8, @NotNull String str9, float f5, int i6, boolean z, @NotNull String str10, @NotNull String str11, @NotNull String str12, boolean z2, @NotNull List<OfferTag> list2, SpecialCategoryTag specialCategoryTag, @NotNull String str13, BadgesEntityResponse badgesEntityResponse, @NotNull String str14, @NotNull String str15, Accessibility accessibility, @NotNull List<ItemInfoTag> list3, @NotNull List<SpecialCategoryTag> list4, boolean z3, @NotNull ItemLevelDiscount itemLevelDiscount, @NotNull ImageView imageView, boolean z4, boolean z5, Ratings ratings, @NotNull List<CustomisationCategory> list5, @NotNull List<CreatorContent> list6, DishPersonalizedMarker dishPersonalizedMarker, int i7, @NotNull ItemCartCategoryType itemCartCategoryType, boolean z6, boolean z7, Eatlists eatlists, @NotNull String str16, @NotNull String str17, @NotNull String str18, boolean z8, @NotNull String str19, @NotNull List<ImageBadges> list7, @NotNull List<String> list8, boolean z9, StaticDishInfo staticDishInfo, @NotNull String str20, @NotNull String str21, ImageBadges.RelativeSize relativeSize, ServeSize serveSize, @NotNull List<ImageBadges> list9, boolean z10, @NotNull String str22, @NotNull String str23, MenuScrollConfig menuScrollConfig, boolean z11, DishOfTheDayPresentation dishOfTheDayPresentation, float f6, @NotNull OfferCategory offerCategory, @NotNull String str24, @NotNull String str25, MastheadPresentation mastheadPresentation, VideoCardInfo videoCardInfo, TextInfo textInfo, TextWithLimiter textWithLimiter, ImageInfoLayoutCard.ItemStyle itemStyle, Footer footer, boolean z12, @NotNull List<String> list10, @NotNull List<PositionedWidgetBadgeList> list11, boolean z13, PriceComparisonComms priceComparisonComms, @NotNull Map<String, String> map, LootMetaInfo lootMetaInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = str2;
        this.category = str3;
        this.description = str4;
        this.image_id = str5;
        this.in_stock = i2;
        this.is_veg = i3;
        this.price = f2;
        this.final_price = f3;
        this.variants = variant;
        this.variants_v2 = variantsV2;
        this.max_addons = i4;
        this.max_free_addons = i5;
        this.out_of_stock_message = str6;
        this.next_available_at_message = str7;
        this.item_attribute = dishAttribute;
        this.default_price = f4;
        this.ribbon = ribbon;
        this.reward_type = str8;
        this.rest_id = str9;
        this.variants_v2_price = f5;
        this.max_quantity = i6;
        this.show_image = z;
        this.type = str10;
        this.text = str11;
        this.sub_text = str12;
        this.show_ribbon = z2;
        this.item_badge = specialCategoryTag;
        this.quantity = str13;
        this.badges_v2 = badgesEntityResponse;
        this.item_nudge_type = str14;
        this.alt_text = str15;
        this.accessibility = accessibility;
        this.is_healthy = z3;
        this.item_level_discount = itemLevelDiscount;
        this.image_view = imageView;
        this.is_bestseller = z4;
        this.is_guiltfree = z5;
        this.ratings = ratings;
        this.dish_personalized_marker = dishPersonalizedMarker;
        this.pre_added_quantity = i7;
        this.item_cart_category_type = itemCartCategoryType;
        this.is_kidcategory = z6;
        this.item_price_strike_off = z7;
        this.eatlists = eatlists;
        this.out_of_stock_image_id = str16;
        this.cart_context = str17;
        this.image_overlay_text = str18;
        this.is_bolt = z8;
        this.bolt_image_id = str19;
        this.has_static_info = z9;
        this.static_dish_info = staticDishInfo;
        this.item_offer_cart_meta = str20;
        this.edgecache_dish_id = str21;
        this.size = relativeSize;
        this.serve_size = serveSize;
        this.is_ninetyninestore_item = z10;
        this.ninetyninestore_image = str22;
        this.parent_id = str23;
        this.menu_scroll_config = menuScrollConfig;
        this.hide_description = z11;
        this.dish_of_the_day_presentation = dishOfTheDayPresentation;
        this.potential_discounted_price = f6;
        this.offer_category = offerCategory;
        this.offer_header = str24;
        this.offer_sub_header = str25;
        this.masthead_presentation = mastheadPresentation;
        this.video_info = videoCardInfo;
        this.name_v2 = textInfo;
        this.description_v2 = textWithLimiter;
        this.media_dimensions = itemStyle;
        this.next_category = footer;
        this.is_promoted = z12;
        this.enable_widget_badges = z13;
        this.price_comparison_comms = priceComparisonComms;
        this.loot_meta_info = lootMetaInfo;
        this.addons = Internal.immutableCopyOf("addons", list);
        this.offer_tags = Internal.immutableCopyOf("offer_tags", list2);
        this.item_info_tags = Internal.immutableCopyOf("item_info_tags", list3);
        this.special_category_tags = Internal.immutableCopyOf("special_category_tags", list4);
        this.customisation_categories = Internal.immutableCopyOf("customisation_categories", list5);
        this.creator_contents = Internal.immutableCopyOf("creator_contents", list6);
        this.image_badges = Internal.immutableCopyOf("image_badges", list7);
        this.offer_ids = Internal.immutableCopyOf("offer_ids", list8);
        this.item_overlay_tags = Internal.immutableCopyOf("item_overlay_tags", list9);
        this.menu_filter_ids = Internal.immutableCopyOf("menu_filter_ids", list10);
        this.widget_badges = Internal.immutableCopyOf("widget_badges", list11);
        this.instrumentation_meta_map = Internal.immutableCopyOf("instrumentation_meta_map", map);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishInfo$Accessibility;", "Lcom/squareup/wire/Message;", "", "", "alt_text", "alt_text_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getAlt_text", "()Ljava/lang/String;", "getAlt_text_cta", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Accessibility extends Message {

        @NotNull
        public static final ProtoAdapter<Accessibility> ADAPTER = new f3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Accessibility.class), "type.googleapis.com/swiggy.presentation.food.v2.DishInfo.Accessibility", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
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
