/*
 * Copyright The OpenTelemetry Authors
 * SPDX-License-Identifier: Apache-2.0
 */

package io.opentelemetry.semconv.incubating;

// DO NOT EDIT, this is an Auto-generated file from
// buildscripts/templates/registry/incubating_java/IncubatingSemanticMetrics.java.j2
@SuppressWarnings("unused")
public final class SystemIncubatingMetrics {
  /** Name of the {@code system.cpu.frequency} metric. */
  public static final String SYSTEM_CPU_FREQUENCY_NAME = "system.cpu.frequency";

  /** Unit of the {@code system.cpu.frequency} metric. */
  public static final String SYSTEM_CPU_FREQUENCY_UNIT = "Hz";

  /** Description of the {@code system.cpu.frequency} metric. */
  public static final String SYSTEM_CPU_FREQUENCY_DESCRIPTION =
      "Operating frequency of the logical CPU in Hertz.";

  /** Name of the {@code system.cpu.linux.pressure.some_time} metric. */
  public static final String SYSTEM_CPU_LINUX_PRESSURE_SOME_TIME_NAME =
      "system.cpu.linux.pressure.some_time";

  /** Unit of the {@code system.cpu.linux.pressure.some_time} metric. */
  public static final String SYSTEM_CPU_LINUX_PRESSURE_SOME_TIME_UNIT = "s";

  /** Description of the {@code system.cpu.linux.pressure.some_time} metric. */
  public static final String SYSTEM_CPU_LINUX_PRESSURE_SOME_TIME_DESCRIPTION =
      "Total time in which at least some runnable tasks were delayed due to a lack of CPU.";

  /** Name of the {@code system.cpu.logical.count} metric. */
  public static final String SYSTEM_CPU_LOGICAL_COUNT_NAME = "system.cpu.logical.count";

  /** Unit of the {@code system.cpu.logical.count} metric. */
  public static final String SYSTEM_CPU_LOGICAL_COUNT_UNIT = "{cpu}";

  /** Description of the {@code system.cpu.logical.count} metric. */
  public static final String SYSTEM_CPU_LOGICAL_COUNT_DESCRIPTION =
      "Reports the number of logical (virtual) processor cores created by the operating system to manage multitasking.";

  /** Name of the {@code system.cpu.physical.count} metric. */
  public static final String SYSTEM_CPU_PHYSICAL_COUNT_NAME = "system.cpu.physical.count";

  /** Unit of the {@code system.cpu.physical.count} metric. */
  public static final String SYSTEM_CPU_PHYSICAL_COUNT_UNIT = "{cpu}";

  /** Description of the {@code system.cpu.physical.count} metric. */
  public static final String SYSTEM_CPU_PHYSICAL_COUNT_DESCRIPTION =
      "Reports the number of actual physical processor cores on the hardware.";

  /** Name of the {@code system.cpu.time} metric. */
  public static final String SYSTEM_CPU_TIME_NAME = "system.cpu.time";

  /** Unit of the {@code system.cpu.time} metric. */
  public static final String SYSTEM_CPU_TIME_UNIT = "s";

  /** Description of the {@code system.cpu.time} metric. */
  public static final String SYSTEM_CPU_TIME_DESCRIPTION =
      "Seconds each logical CPU spent on each mode.";

  /** Name of the {@code system.cpu.utilization} metric. */
  public static final String SYSTEM_CPU_UTILIZATION_NAME = "system.cpu.utilization";

  /** Unit of the {@code system.cpu.utilization} metric. */
  public static final String SYSTEM_CPU_UTILIZATION_UNIT = "1";

  /** Description of the {@code system.cpu.utilization} metric. */
  public static final String SYSTEM_CPU_UTILIZATION_DESCRIPTION =
      "For each logical CPU, the utilization is calculated as the change in cumulative CPU time (cpu.time) over a measurement interval, divided by the elapsed time.";

  /** Name of the {@code system.disk.io} metric. */
  public static final String SYSTEM_DISK_IO_NAME = "system.disk.io";

  /** Unit of the {@code system.disk.io} metric. */
  public static final String SYSTEM_DISK_IO_UNIT = "By";

  /** Description of the {@code system.disk.io} metric. */
  public static final String SYSTEM_DISK_IO_DESCRIPTION = "Disk bytes transferred.";

  /** Name of the {@code system.disk.io_time} metric. */
  public static final String SYSTEM_DISK_IO_TIME_NAME = "system.disk.io_time";

  /** Unit of the {@code system.disk.io_time} metric. */
  public static final String SYSTEM_DISK_IO_TIME_UNIT = "s";

  /** Description of the {@code system.disk.io_time} metric. */
  public static final String SYSTEM_DISK_IO_TIME_DESCRIPTION = "Time disk spent activated.";

  /** Name of the {@code system.disk.limit} metric. */
  public static final String SYSTEM_DISK_LIMIT_NAME = "system.disk.limit";

  /** Unit of the {@code system.disk.limit} metric. */
  public static final String SYSTEM_DISK_LIMIT_UNIT = "By";

  /** Description of the {@code system.disk.limit} metric. */
  public static final String SYSTEM_DISK_LIMIT_DESCRIPTION =
      "The total storage capacity of the disk.";

  /** Name of the {@code system.disk.merged} metric. */
  public static final String SYSTEM_DISK_MERGED_NAME = "system.disk.merged";

  /** Unit of the {@code system.disk.merged} metric. */
  public static final String SYSTEM_DISK_MERGED_UNIT = "{operation}";

  /** Description of the {@code system.disk.merged} metric. */
  public static final String SYSTEM_DISK_MERGED_DESCRIPTION =
      "The number of disk reads/writes merged into single physical disk access operations.";

  /** Name of the {@code system.disk.operation_time} metric. */
  public static final String SYSTEM_DISK_OPERATION_TIME_NAME = "system.disk.operation_time";

  /** Unit of the {@code system.disk.operation_time} metric. */
  public static final String SYSTEM_DISK_OPERATION_TIME_UNIT = "s";

  /** Description of the {@code system.disk.operation_time} metric. */
  public static final String SYSTEM_DISK_OPERATION_TIME_DESCRIPTION =
      "Sum of the time each operation took to complete.";

  /** Name of the {@code system.disk.operations} metric. */
  public static final String SYSTEM_DISK_OPERATIONS_NAME = "system.disk.operations";

  /** Unit of the {@code system.disk.operations} metric. */
  public static final String SYSTEM_DISK_OPERATIONS_UNIT = "{operation}";

  /** Description of the {@code system.disk.operations} metric. */
  public static final String SYSTEM_DISK_OPERATIONS_DESCRIPTION = "Disk operations count.";

  /** Name of the {@code system.filesystem.limit} metric. */
  public static final String SYSTEM_FILESYSTEM_LIMIT_NAME = "system.filesystem.limit";

  /** Unit of the {@code system.filesystem.limit} metric. */
  public static final String SYSTEM_FILESYSTEM_LIMIT_UNIT = "By";

  /** Description of the {@code system.filesystem.limit} metric. */
  public static final String SYSTEM_FILESYSTEM_LIMIT_DESCRIPTION =
      "The total storage capacity of the filesystem.";

  /** Name of the {@code system.filesystem.lock.count} metric. */
  public static final String SYSTEM_FILESYSTEM_LOCK_COUNT_NAME = "system.filesystem.lock.count";

  /** Unit of the {@code system.filesystem.lock.count} metric. */
  public static final String SYSTEM_FILESYSTEM_LOCK_COUNT_UNIT = "{lock}";

  /** Description of the {@code system.filesystem.lock.count} metric. */
  public static final String SYSTEM_FILESYSTEM_LOCK_COUNT_DESCRIPTION = "Filesystem lock counts.";

  /** Name of the {@code system.filesystem.usage} metric. */
  public static final String SYSTEM_FILESYSTEM_USAGE_NAME = "system.filesystem.usage";

  /** Unit of the {@code system.filesystem.usage} metric. */
  public static final String SYSTEM_FILESYSTEM_USAGE_UNIT = "By";

  /** Description of the {@code system.filesystem.usage} metric. */
  public static final String SYSTEM_FILESYSTEM_USAGE_DESCRIPTION =
      "Reports a filesystem's space usage across different states.";

  /** Name of the {@code system.filesystem.utilization} metric. */
  public static final String SYSTEM_FILESYSTEM_UTILIZATION_NAME = "system.filesystem.utilization";

  /** Unit of the {@code system.filesystem.utilization} metric. */
  public static final String SYSTEM_FILESYSTEM_UTILIZATION_UNIT = "1";

  /** Description of the {@code system.filesystem.utilization} metric. */
  public static final String SYSTEM_FILESYSTEM_UTILIZATION_DESCRIPTION =
      "Fraction of filesystem bytes used.";

  /** Name of the {@code system.io.linux.pressure.full_time} metric. */
  public static final String SYSTEM_IO_LINUX_PRESSURE_FULL_TIME_NAME =
      "system.io.linux.pressure.full_time";

  /** Unit of the {@code system.io.linux.pressure.full_time} metric. */
  public static final String SYSTEM_IO_LINUX_PRESSURE_FULL_TIME_UNIT = "s";

  /** Description of the {@code system.io.linux.pressure.full_time} metric. */
  public static final String SYSTEM_IO_LINUX_PRESSURE_FULL_TIME_DESCRIPTION =
      "Total time in which all non-idle tasks were stalled simultaneously waiting for IO.";

  /** Name of the {@code system.io.linux.pressure.some_time} metric. */
  public static final String SYSTEM_IO_LINUX_PRESSURE_SOME_TIME_NAME =
      "system.io.linux.pressure.some_time";

  /** Unit of the {@code system.io.linux.pressure.some_time} metric. */
  public static final String SYSTEM_IO_LINUX_PRESSURE_SOME_TIME_UNIT = "s";

  /** Description of the {@code system.io.linux.pressure.some_time} metric. */
  public static final String SYSTEM_IO_LINUX_PRESSURE_SOME_TIME_DESCRIPTION =
      "Total time in which at least some non-idle tasks were stalled waiting for IO.";

  /** Name of the {@code system.irq.linux.pressure.full_time} metric. */
  public static final String SYSTEM_IRQ_LINUX_PRESSURE_FULL_TIME_NAME =
      "system.irq.linux.pressure.full_time";

  /** Unit of the {@code system.irq.linux.pressure.full_time} metric. */
  public static final String SYSTEM_IRQ_LINUX_PRESSURE_FULL_TIME_UNIT = "s";

  /** Description of the {@code system.irq.linux.pressure.full_time} metric. */
  public static final String SYSTEM_IRQ_LINUX_PRESSURE_FULL_TIME_DESCRIPTION =
      "Total time in which all non-idle tasks were stalled due to IRQ or softirq handling.";

  /**
   * Name of the {@code system.linux.memory.available} metric.
   *
   * @deprecated Replaced by {@code system.memory.linux.available}.
   */
  @Deprecated
  public static final String SYSTEM_LINUX_MEMORY_AVAILABLE_NAME = "system.linux.memory.available";

  /**
   * Unit of the {@code system.linux.memory.available} metric.
   *
   * @deprecated Replaced by {@code system.memory.linux.available}.
   */
  @Deprecated public static final String SYSTEM_LINUX_MEMORY_AVAILABLE_UNIT = "{packet}";

  /**
   * Description of the {@code system.linux.memory.available} metric.
   *
   * @deprecated Replaced by {@code system.memory.linux.available}.
   */
  @Deprecated
  public static final String SYSTEM_LINUX_MEMORY_AVAILABLE_DESCRIPTION =
      "The number of packets transferred.";

  /**
   * Name of the {@code system.linux.memory.slab.usage} metric.
   *
   * @deprecated Replaced by {@code system.memory.linux.slab.usage}.
   */
  @Deprecated
  public static final String SYSTEM_LINUX_MEMORY_SLAB_USAGE_NAME = "system.linux.memory.slab.usage";

  /**
   * Unit of the {@code system.linux.memory.slab.usage} metric.
   *
   * @deprecated Replaced by {@code system.memory.linux.slab.usage}.
   */
  @Deprecated public static final String SYSTEM_LINUX_MEMORY_SLAB_USAGE_UNIT = "{packet}";

  /**
   * Description of the {@code system.linux.memory.slab.usage} metric.
   *
   * @deprecated Replaced by {@code system.memory.linux.slab.usage}.
   */
  @Deprecated
  public static final String SYSTEM_LINUX_MEMORY_SLAB_USAGE_DESCRIPTION =
      "The number of packets transferred.";

  /** Name of the {@code system.memory.limit} metric. */
  public static final String SYSTEM_MEMORY_LIMIT_NAME = "system.memory.limit";

  /** Unit of the {@code system.memory.limit} metric. */
  public static final String SYSTEM_MEMORY_LIMIT_UNIT = "By";

  /** Description of the {@code system.memory.limit} metric. */
  public static final String SYSTEM_MEMORY_LIMIT_DESCRIPTION =
      "Total virtual memory available in the system.";

  /** Name of the {@code system.memory.linux.available} metric. */
  public static final String SYSTEM_MEMORY_LINUX_AVAILABLE_NAME = "system.memory.linux.available";

  /** Unit of the {@code system.memory.linux.available} metric. */
  public static final String SYSTEM_MEMORY_LINUX_AVAILABLE_UNIT = "By";

  /** Description of the {@code system.memory.linux.available} metric. */
  public static final String SYSTEM_MEMORY_LINUX_AVAILABLE_DESCRIPTION =
      "An estimate of how much memory is available for starting new applications, without causing swapping.";

  /** Name of the {@code system.memory.linux.buffers} metric. */
  public static final String SYSTEM_MEMORY_LINUX_BUFFERS_NAME = "system.memory.linux.buffers";

  /** Unit of the {@code system.memory.linux.buffers} metric. */
  public static final String SYSTEM_MEMORY_LINUX_BUFFERS_UNIT = "By";

  /** Description of the {@code system.memory.linux.buffers} metric. */
  public static final String SYSTEM_MEMORY_LINUX_BUFFERS_DESCRIPTION =
      "Memory used by kernel buffers.";

  /** Name of the {@code system.memory.linux.cached} metric. */
  public static final String SYSTEM_MEMORY_LINUX_CACHED_NAME = "system.memory.linux.cached";

  /** Unit of the {@code system.memory.linux.cached} metric. */
  public static final String SYSTEM_MEMORY_LINUX_CACHED_UNIT = "By";

  /** Description of the {@code system.memory.linux.cached} metric. */
  public static final String SYSTEM_MEMORY_LINUX_CACHED_DESCRIPTION =
      "Memory used by the page cache.";

  /** Name of the {@code system.memory.linux.free} metric. */
  public static final String SYSTEM_MEMORY_LINUX_FREE_NAME = "system.memory.linux.free";

  /** Unit of the {@code system.memory.linux.free} metric. */
  public static final String SYSTEM_MEMORY_LINUX_FREE_UNIT = "By";

  /** Description of the {@code system.memory.linux.free} metric. */
  public static final String SYSTEM_MEMORY_LINUX_FREE_DESCRIPTION =
      "Physical memory left completely unused by the system, excluding memory used by buffers and the page cache.";

  /** Name of the {@code system.memory.linux.hugepages.limit} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_LIMIT_NAME =
      "system.memory.linux.hugepages.limit";

  /** Unit of the {@code system.memory.linux.hugepages.limit} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_LIMIT_UNIT = "{page}";

  /** Description of the {@code system.memory.linux.hugepages.limit} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_LIMIT_DESCRIPTION =
      "Total number of hugepages available.";

  /** Name of the {@code system.memory.linux.hugepages.page_size} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_PAGE_SIZE_NAME =
      "system.memory.linux.hugepages.page_size";

  /** Unit of the {@code system.memory.linux.hugepages.page_size} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_PAGE_SIZE_UNIT = "By";

  /** Description of the {@code system.memory.linux.hugepages.page_size} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_PAGE_SIZE_DESCRIPTION =
      "System hugepage size in bytes.";

  /** Name of the {@code system.memory.linux.hugepages.reserved} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_RESERVED_NAME =
      "system.memory.linux.hugepages.reserved";

  /** Unit of the {@code system.memory.linux.hugepages.reserved} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_RESERVED_UNIT = "{page}";

  /** Description of the {@code system.memory.linux.hugepages.reserved} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_RESERVED_DESCRIPTION =
      "Number of reserved hugepages.";

  /** Name of the {@code system.memory.linux.hugepages.surplus} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_SURPLUS_NAME =
      "system.memory.linux.hugepages.surplus";

  /** Unit of the {@code system.memory.linux.hugepages.surplus} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_SURPLUS_UNIT = "{page}";

  /** Description of the {@code system.memory.linux.hugepages.surplus} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_SURPLUS_DESCRIPTION =
      "Number of surplus hugepages.";

  /** Name of the {@code system.memory.linux.hugepages.usage} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_USAGE_NAME =
      "system.memory.linux.hugepages.usage";

  /** Unit of the {@code system.memory.linux.hugepages.usage} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_USAGE_UNIT = "{page}";

  /** Description of the {@code system.memory.linux.hugepages.usage} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_USAGE_DESCRIPTION =
      "Number of hugepages in use by state.";

  /** Name of the {@code system.memory.linux.hugepages.utilization} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_UTILIZATION_NAME =
      "system.memory.linux.hugepages.utilization";

  /** Unit of the {@code system.memory.linux.hugepages.utilization} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_UTILIZATION_UNIT = "1";

  /** Description of the {@code system.memory.linux.hugepages.utilization} metric. */
  public static final String SYSTEM_MEMORY_LINUX_HUGEPAGES_UTILIZATION_DESCRIPTION =
      "Percentage of hugepages in use by state.";

  /** Name of the {@code system.memory.linux.pressure.full_time} metric. */
  public static final String SYSTEM_MEMORY_LINUX_PRESSURE_FULL_TIME_NAME =
      "system.memory.linux.pressure.full_time";

  /** Unit of the {@code system.memory.linux.pressure.full_time} metric. */
  public static final String SYSTEM_MEMORY_LINUX_PRESSURE_FULL_TIME_UNIT = "s";

  /** Description of the {@code system.memory.linux.pressure.full_time} metric. */
  public static final String SYSTEM_MEMORY_LINUX_PRESSURE_FULL_TIME_DESCRIPTION =
      "Total time in which all non-idle tasks were stalled simultaneously due to a lack of memory.";

  /** Name of the {@code system.memory.linux.pressure.some_time} metric. */
  public static final String SYSTEM_MEMORY_LINUX_PRESSURE_SOME_TIME_NAME =
      "system.memory.linux.pressure.some_time";

  /** Unit of the {@code system.memory.linux.pressure.some_time} metric. */
  public static final String SYSTEM_MEMORY_LINUX_PRESSURE_SOME_TIME_UNIT = "s";

  /** Description of the {@code system.memory.linux.pressure.some_time} metric. */
  public static final String SYSTEM_MEMORY_LINUX_PRESSURE_SOME_TIME_DESCRIPTION =
      "Total time in which at least some non-idle tasks were stalled due to a lack of memory.";

  /** Name of the {@code system.memory.linux.shared} metric. */
  public static final String SYSTEM_MEMORY_LINUX_SHARED_NAME = "system.memory.linux.shared";

  /** Unit of the {@code system.memory.linux.shared} metric. */
  public static final String SYSTEM_MEMORY_LINUX_SHARED_UNIT = "By";

  /** Description of the {@code system.memory.linux.shared} metric. */
  public static final String SYSTEM_MEMORY_LINUX_SHARED_DESCRIPTION =
      "Shared memory used (mostly by tmpfs).";

  /** Name of the {@code system.memory.linux.slab.usage} metric. */
  public static final String SYSTEM_MEMORY_LINUX_SLAB_USAGE_NAME = "system.memory.linux.slab.usage";

  /** Unit of the {@code system.memory.linux.slab.usage} metric. */
  public static final String SYSTEM_MEMORY_LINUX_SLAB_USAGE_UNIT = "By";

  /** Description of the {@code system.memory.linux.slab.usage} metric. */
  public static final String SYSTEM_MEMORY_LINUX_SLAB_USAGE_DESCRIPTION =
      "Reports the memory used by the Linux kernel for managing caches of frequently used objects.";

  /**
   * Name of the {@code system.memory.shared} metric.
   *
   * @deprecated Replaced by {@code system.memory.linux.shared}.
   */
  @Deprecated public static final String SYSTEM_MEMORY_SHARED_NAME = "system.memory.shared";

  /**
   * Unit of the {@code system.memory.shared} metric.
   *
   * @deprecated Replaced by {@code system.memory.linux.shared}.
   */
  @Deprecated public static final String SYSTEM_MEMORY_SHARED_UNIT = "By";

  /**
   * Description of the {@code system.memory.shared} metric.
   *
   * @deprecated Replaced by {@code system.memory.linux.shared}.
   */
  @Deprecated
  public static final String SYSTEM_MEMORY_SHARED_DESCRIPTION =
      "Deprecated, use `system.memory.linux.shared` instead.";

  /** Name of the {@code system.memory.usage} metric. */
  public static final String SYSTEM_MEMORY_USAGE_NAME = "system.memory.usage";

  /** Unit of the {@code system.memory.usage} metric. */
  public static final String SYSTEM_MEMORY_USAGE_UNIT = "By";

  /** Description of the {@code system.memory.usage} metric. */
  public static final String SYSTEM_MEMORY_USAGE_DESCRIPTION = "Reports memory by state.";

  /** Name of the {@code system.memory.utilization} metric. */
  public static final String SYSTEM_MEMORY_UTILIZATION_NAME = "system.memory.utilization";

  /** Unit of the {@code system.memory.utilization} metric. */
  public static final String SYSTEM_MEMORY_UTILIZATION_UNIT = "1";

  /** Description of the {@code system.memory.utilization} metric. */
  public static final String SYSTEM_MEMORY_UTILIZATION_DESCRIPTION =
      "Fraction of memory bytes by state.";

  /** Name of the {@code system.network.connection.count} metric. */
  public static final String SYSTEM_NETWORK_CONNECTION_COUNT_NAME =
      "system.network.connection.count";

  /** Unit of the {@code system.network.connection.count} metric. */
  public static final String SYSTEM_NETWORK_CONNECTION_COUNT_UNIT = "{connection}";

  /** Description of the {@code system.network.connection.count} metric. */
  public static final String SYSTEM_NETWORK_CONNECTION_COUNT_DESCRIPTION =
      "The number of connections.";

  /**
   * Name of the {@code system.network.connections} metric.
   *
   * @deprecated Replaced by {@code system.network.connection.count}.
   */
  @Deprecated
  public static final String SYSTEM_NETWORK_CONNECTIONS_NAME = "system.network.connections";

  /**
   * Unit of the {@code system.network.connections} metric.
   *
   * @deprecated Replaced by {@code system.network.connection.count}.
   */
  @Deprecated public static final String SYSTEM_NETWORK_CONNECTIONS_UNIT = "{connection}";

  /**
   * Description of the {@code system.network.connections} metric.
   *
   * @deprecated Replaced by {@code system.network.connection.count}.
   */
  @Deprecated
  public static final String SYSTEM_NETWORK_CONNECTIONS_DESCRIPTION =
      "Deprecated, use `system.network.connection.count` instead.";

  /**
   * Name of the {@code system.network.dropped} metric.
   *
   * @deprecated Replaced by {@code system.network.packet.dropped}.
   */
  @Deprecated public static final String SYSTEM_NETWORK_DROPPED_NAME = "system.network.dropped";

  /**
   * Unit of the {@code system.network.dropped} metric.
   *
   * @deprecated Replaced by {@code system.network.packet.dropped}.
   */
  @Deprecated public static final String SYSTEM_NETWORK_DROPPED_UNIT = "{packet}";

  /**
   * Description of the {@code system.network.dropped} metric.
   *
   * @deprecated Replaced by {@code system.network.packet.dropped}.
   */
  @Deprecated
  public static final String SYSTEM_NETWORK_DROPPED_DESCRIPTION =
      "Count of packets that are dropped or discarded even though there was no error.";

  /** Name of the {@code system.network.errors} metric. */
  public static final String SYSTEM_NETWORK_ERRORS_NAME = "system.network.errors";

  /** Unit of the {@code system.network.errors} metric. */
  public static final String SYSTEM_NETWORK_ERRORS_UNIT = "{error}";

  /** Description of the {@code system.network.errors} metric. */
  public static final String SYSTEM_NETWORK_ERRORS_DESCRIPTION =
      "Count of network errors detected.";

  /** Name of the {@code system.network.io} metric. */
  public static final String SYSTEM_NETWORK_IO_NAME = "system.network.io";

  /** Unit of the {@code system.network.io} metric. */
  public static final String SYSTEM_NETWORK_IO_UNIT = "By";

  /** Description of the {@code system.network.io} metric. */
  public static final String SYSTEM_NETWORK_IO_DESCRIPTION =
      "The number of bytes transmitted and received.";

  /** Name of the {@code system.network.packet.count} metric. */
  public static final String SYSTEM_NETWORK_PACKET_COUNT_NAME = "system.network.packet.count";

  /** Unit of the {@code system.network.packet.count} metric. */
  public static final String SYSTEM_NETWORK_PACKET_COUNT_UNIT = "{packet}";

  /** Description of the {@code system.network.packet.count} metric. */
  public static final String SYSTEM_NETWORK_PACKET_COUNT_DESCRIPTION =
      "The number of packets transferred.";

  /** Name of the {@code system.network.packet.dropped} metric. */
  public static final String SYSTEM_NETWORK_PACKET_DROPPED_NAME = "system.network.packet.dropped";

  /** Unit of the {@code system.network.packet.dropped} metric. */
  public static final String SYSTEM_NETWORK_PACKET_DROPPED_UNIT = "{packet}";

  /** Description of the {@code system.network.packet.dropped} metric. */
  public static final String SYSTEM_NETWORK_PACKET_DROPPED_DESCRIPTION =
      "Count of packets that are dropped or discarded even though there was no error.";

  /**
   * Name of the {@code system.network.packets} metric.
   *
   * @deprecated Replaced by {@code system.network.packet.count}.
   */
  @Deprecated public static final String SYSTEM_NETWORK_PACKETS_NAME = "system.network.packets";

  /**
   * Unit of the {@code system.network.packets} metric.
   *
   * @deprecated Replaced by {@code system.network.packet.count}.
   */
  @Deprecated public static final String SYSTEM_NETWORK_PACKETS_UNIT = "{packet}";

  /**
   * Description of the {@code system.network.packets} metric.
   *
   * @deprecated Replaced by {@code system.network.packet.count}.
   */
  @Deprecated
  public static final String SYSTEM_NETWORK_PACKETS_DESCRIPTION =
      "The number of packets transferred.";

  /** Name of the {@code system.paging.faults} metric. */
  public static final String SYSTEM_PAGING_FAULTS_NAME = "system.paging.faults";

  /** Unit of the {@code system.paging.faults} metric. */
  public static final String SYSTEM_PAGING_FAULTS_UNIT = "{fault}";

  /** Description of the {@code system.paging.faults} metric. */
  public static final String SYSTEM_PAGING_FAULTS_DESCRIPTION = "The number of page faults.";

  /** Name of the {@code system.paging.operations} metric. */
  public static final String SYSTEM_PAGING_OPERATIONS_NAME = "system.paging.operations";

  /** Unit of the {@code system.paging.operations} metric. */
  public static final String SYSTEM_PAGING_OPERATIONS_UNIT = "{operation}";

  /** Description of the {@code system.paging.operations} metric. */
  public static final String SYSTEM_PAGING_OPERATIONS_DESCRIPTION =
      "The number of paging operations.";

  /** Name of the {@code system.paging.usage} metric. */
  public static final String SYSTEM_PAGING_USAGE_NAME = "system.paging.usage";

  /** Unit of the {@code system.paging.usage} metric. */
  public static final String SYSTEM_PAGING_USAGE_UNIT = "By";

  /** Description of the {@code system.paging.usage} metric. */
  public static final String SYSTEM_PAGING_USAGE_DESCRIPTION =
      "UNIX swap or windows pagefile usage.";

  /** Name of the {@code system.paging.utilization} metric. */
  public static final String SYSTEM_PAGING_UTILIZATION_NAME = "system.paging.utilization";

  /** Unit of the {@code system.paging.utilization} metric. */
  public static final String SYSTEM_PAGING_UTILIZATION_UNIT = "1";

  /** Description of the {@code system.paging.utilization} metric. */
  public static final String SYSTEM_PAGING_UTILIZATION_DESCRIPTION =
      "Swap (UNIX) or pagefile (windows) utilization.";

  /** Name of the {@code system.process.count} metric. */
  public static final String SYSTEM_PROCESS_COUNT_NAME = "system.process.count";

  /** Unit of the {@code system.process.count} metric. */
  public static final String SYSTEM_PROCESS_COUNT_UNIT = "{process}";

  /** Description of the {@code system.process.count} metric. */
  public static final String SYSTEM_PROCESS_COUNT_DESCRIPTION =
      "Total number of processes in each state.";

  /** Name of the {@code system.process.created} metric. */
  public static final String SYSTEM_PROCESS_CREATED_NAME = "system.process.created";

  /** Unit of the {@code system.process.created} metric. */
  public static final String SYSTEM_PROCESS_CREATED_UNIT = "{process}";

  /** Description of the {@code system.process.created} metric. */
  public static final String SYSTEM_PROCESS_CREATED_DESCRIPTION =
      "Total number of processes created over uptime of the host.";

  /** Name of the {@code system.process.limit} metric. */
  public static final String SYSTEM_PROCESS_LIMIT_NAME = "system.process.limit";

  /** Unit of the {@code system.process.limit} metric. */
  public static final String SYSTEM_PROCESS_LIMIT_UNIT = "{thread}";

  /** Description of the {@code system.process.limit} metric. */
  public static final String SYSTEM_PROCESS_LIMIT_DESCRIPTION =
      "The maximum number of concurrent processes/tasks allowed by the operating system.";

  /** Name of the {@code system.uptime} metric. */
  public static final String SYSTEM_UPTIME_NAME = "system.uptime";

  /** Unit of the {@code system.uptime} metric. */
  public static final String SYSTEM_UPTIME_UNIT = "s";

  /** Description of the {@code system.uptime} metric. */
  public static final String SYSTEM_UPTIME_DESCRIPTION = "The time the system has been running.";

  private SystemIncubatingMetrics() {}
}
