/*
 * Copyright The OpenTelemetry Authors
 * SPDX-License-Identifier: Apache-2.0
 */

package io.opentelemetry.semconv.incubating;

import static io.opentelemetry.api.common.AttributeKey.longKey;
import static io.opentelemetry.api.common.AttributeKey.stringKey;

import io.opentelemetry.api.common.AttributeKey;

// DO NOT EDIT, this is an Auto-generated file from
// buildscripts/templates/registry/incubating_java/IncubatingSemanticAttributes.java.j2
@SuppressWarnings("unused")
public final class RabbitmqIncubatingAttributes {
  /**
   * The RabbitMQ cluster name, obtained from the broker metadata exposed through the RabbitMQ
   * client API.
   *
   * <p>Notes:
   *
   * <p>RabbitMQ derives the default <a
   * href="https://www.rabbitmq.com/docs/configure#cluster-name">cluster name</a> from the first
   * node in the cluster.
   */
  public static final AttributeKey<String> RABBITMQ_CLUSTER_NAME =
      stringKey("rabbitmq.cluster.name");

  /** RabbitMQ message routing key. */
  public static final AttributeKey<String> RABBITMQ_DESTINATION_ROUTING_KEY =
      stringKey("rabbitmq.destination.routing_key");

  /** RabbitMQ message delivery tag */
  public static final AttributeKey<Long> RABBITMQ_MESSAGE_DELIVERY_TAG =
      longKey("rabbitmq.message.delivery_tag");

  /**
   * The name of the RabbitMQ virtual host that the messaging operation is scoped to.
   *
   * <p>Notes:
   *
   * <p>RabbitMQ <a href="https://www.rabbitmq.com/docs/vhosts">virtual hosts</a> provide logical
   * grouping and separation of resources (exchanges, queues, bindings) within a single broker or
   * cluster.
   */
  public static final AttributeKey<String> RABBITMQ_VHOST_NAME = stringKey("rabbitmq.vhost.name");

  // Enum definitions

  private RabbitmqIncubatingAttributes() {}
}
