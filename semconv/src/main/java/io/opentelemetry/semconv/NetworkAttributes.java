/*
 * Copyright The OpenTelemetry Authors
 * SPDX-License-Identifier: Apache-2.0
 */

package io.opentelemetry.semconv;

import static io.opentelemetry.api.common.AttributeKey.longKey;
import static io.opentelemetry.api.common.AttributeKey.stringKey;

import io.opentelemetry.api.common.AttributeKey;

// DO NOT EDIT, this is an Auto-generated file from
// buildscripts/templates/registry/java/SemanticAttributes.java.j2
@SuppressWarnings("unused")
public final class NetworkAttributes {
  /** Local address of the network connection - IP address or UNIX domain socket name. */
  public static final AttributeKey<String> NETWORK_LOCAL_ADDRESS =
      stringKey("network.local.address");

  /** Local port number of the network connection. */
  public static final AttributeKey<Long> NETWORK_LOCAL_PORT = longKey("network.local.port");

  /** Peer address of the network connection - IP address or UNIX domain socket name. */
  public static final AttributeKey<String> NETWORK_PEER_ADDRESS = stringKey("network.peer.address");

  /** Peer port number of the network connection. */
  public static final AttributeKey<Long> NETWORK_PEER_PORT = longKey("network.peer.port");

  /**
   * <a href="https://wikipedia.org/wiki/Application_layer">OSI application layer</a> or non-OSI
   * equivalent.
   *
   * <p>Notes:
   *
   * <p>The value SHOULD be normalized to lowercase.
   */
  public static final AttributeKey<String> NETWORK_PROTOCOL_NAME =
      stringKey("network.protocol.name");

  /**
   * The actual version of the protocol used for network communication.
   *
   * <p>Notes:
   *
   * <p>If protocol version is subject to negotiation (for example using <a
   * href="https://www.rfc-editor.org/rfc/rfc7301.html">ALPN</a>), this attribute SHOULD be set to
   * the negotiated version. If the actual protocol version is not known, this attribute SHOULD NOT
   * be set.
   */
  public static final AttributeKey<String> NETWORK_PROTOCOL_VERSION =
      stringKey("network.protocol.version");

  /**
   * <a href="https://wikipedia.org/wiki/Transport_layer">OSI transport layer</a>, <a
   * href="https://www.iana.org/assignments/protocol-numbers">IANA protocol number</a> keyword for
   * IP packets, or <a href="https://wikipedia.org/wiki/Inter-process_communication">inter-process
   * communication method</a>.
   *
   * <p>Notes:
   *
   * <p>The value SHOULD be normalized to lowercase.
   *
   * <p>For IP packets, well-known values are IANA protocol-number keywords, lowercased (<a
   * href="https://www.iana.org/assignments/protocol-numbers">Assigned Internet Protocol
   * Numbers</a>) from the IPv4 {@code Protocol} or IPv6 {@code Next Header} field. {@code ipv4} and
   * {@code ipv6} mean IP-in-IP encapsulation, not {@code network.type}. {@code pipe}, {@code unix},
   * and {@code quic} are not IANA protocol numbers.
   *
   * <p>Consider always setting the transport when setting a port number, since a port number is
   * ambiguous without knowing the transport. For example different processes could be listening on
   * TCP port 12345 and UDP port 12345.
   *
   * <p>If the instrumentation unwraps IP-in-IP, GRE, or ESP, it SHOULD set {@code
   * network.transport} to the inner protocol. Otherwise it MAY emit {@code ipv4}, {@code ipv6},
   * {@code gre}, or {@code esp}.
   */
  public static final AttributeKey<String> NETWORK_TRANSPORT = stringKey("network.transport");

  /**
   * <a href="https://wikipedia.org/wiki/EtherType">EtherType</a> of the observed frame, or <a
   * href="https://wikipedia.org/wiki/Network_layer">OSI network layer</a> / non-OSI equivalent for
   * non-Ethernet networks.
   *
   * <p>Notes:
   *
   * <p>The value SHOULD be normalized to lowercase.
   *
   * <p>Well-known values are IEEE 802 EtherTypes. See <a
   * href="https://www.iana.org/assignments/ieee-802-numbers#ieee-802-numbers-1">IANA IEEE 802
   * Numbers</a>. An EtherType may name an L2 encapsulation ({@code vlan}) or an L3 payload ({@code
   * ipv4}).
   *
   * <p>If the instrumentation unwraps L2 encapsulations ({@code vlan}, {@code qinq}, {@code
   * macsec}, {@code pbb}), it SHOULD set {@code network.type} to the inner EtherType. Otherwise it
   * MAY emit the encapsulation type.
   *
   * <p>{@code ipv4} and {@code ipv6} here are EtherTypes, not IANA protocol numbers.
   */
  public static final AttributeKey<String> NETWORK_TYPE = stringKey("network.type");

  // Enum definition
  /** Values for {@link #NETWORK_TRANSPORT}. */
  public static final class NetworkTransportValues {
    /** TCP (IANA protocol 6) */
    public static final String TCP = "tcp";

    /** UDP (IANA protocol 17) */
    public static final String UDP = "udp";

    /** Named or anonymous pipe. Not IANA protocol 131 (Private IP Encapsulation within IP). */
    public static final String PIPE = "pipe";

    /** UNIX domain socket */
    public static final String UNIX = "unix";

    /** QUIC transport protocol. Not an IANA protocol number; QUIC typically runs over UDP. */
    public static final String QUIC = "quic";

    private NetworkTransportValues() {}
  }

  // Enum definition
  /** Values for {@link #NETWORK_TYPE}. */
  public static final class NetworkTypeValues {
    /** IPv4 (EtherType 0x0800) */
    public static final String IPV4 = "ipv4";

    /** IPv6 (EtherType 0x86DD) */
    public static final String IPV6 = "ipv6";

    private NetworkTypeValues() {}
  }

  private NetworkAttributes() {}
}
