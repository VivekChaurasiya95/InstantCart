package org.jose4j.jwe;

import java.security.Key;

/* JADX INFO: loaded from: classes8.dex */
public interface l extends org.jose4j.jwa.a {
    void a(Key key, f fVar);

    void b(Key key, f fVar);

    Key e(in.swiggy.klytics.transformer.c cVar, byte[] bArr, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar);

    in.swiggy.klytics.transformer.c g(Key key, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar);

    in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a j(Key key, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, byte[] bArr, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar);
}
