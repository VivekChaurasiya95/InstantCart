package com.newrelic.agent.android;

import com.newrelic.agent.android.util.Constants;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class HttpHeaders {
    public static final String OPERATION_ID = "operationId";
    public static final String OPERATION_NAME = "operationName";
    public static final String OPERATION_TYPE = "operationType";
    protected static final AtomicReference<HttpHeaders> instance = new AtomicReference<>(new HttpHeaders());
    private final Set<String> httpHeaders;

    private HttpHeaders() {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.httpHeaders = copyOnWriteArraySet;
        copyOnWriteArraySet.add(Constants.ApolloGraphQLHeader.OPERATION_NAME);
        copyOnWriteArraySet.add(Constants.ApolloGraphQLHeader.OPERATION_ID);
        copyOnWriteArraySet.add(Constants.ApolloGraphQLHeader.OPERATION_TYPE);
    }

    public static HttpHeaders getInstance() {
        return instance.get();
    }

    public static String translateApolloHeader(String str) {
        str.getClass();
        switch (str) {
            case "X-APOLLO-OPERATION-NAME":
                return OPERATION_NAME;
            case "X-APOLLO-OPERATION-TYPE":
                return OPERATION_TYPE;
            case "X-APOLLO-OPERATION-ID":
                return OPERATION_ID;
            default:
                return str;
        }
    }

    public void addHttpHeaderAsAttribute(String str) {
        this.httpHeaders.add(str);
    }

    public boolean addHttpHeadersAsAttributes(List<String> list) {
        return this.httpHeaders.addAll(list);
    }

    public Set<String> getHttpHeaders() {
        return this.httpHeaders;
    }

    public void removeHttpHeaderAsAttribute(String str) {
        if (Constants.ApolloGraphQLHeader.OPERATION_ID.equalsIgnoreCase(str) || Constants.ApolloGraphQLHeader.OPERATION_NAME.equalsIgnoreCase(str) || Constants.ApolloGraphQLHeader.OPERATION_TYPE.equalsIgnoreCase(str)) {
            return;
        }
        this.httpHeaders.remove(str);
    }
}
